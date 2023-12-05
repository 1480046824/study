package com.yq.luckdraw.service.impl;

import com.yq.luckdraw.mapper.PrizeMapper;
import com.yq.luckdraw.mapper.ProbabilityMapper;
import com.yq.luckdraw.mapper.RecordMapper;
import com.yq.luckdraw.pojo.Pager;
import com.yq.luckdraw.pojo.Prize;
import com.yq.luckdraw.pojo.Probability;
import com.yq.luckdraw.pojo.User;
import com.yq.luckdraw.pojo.dto.PrizeDto;
import com.yq.luckdraw.service.PrizeService;
import com.yq.luckdraw.utils.UserSession;
import com.yq.luckdraw.utils.exception.BusinessException;
import com.yq.luckdraw.utils.exception.SystemException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * @Classname PrizeServiceImpl
 * @Description
 * @Date 2023/10/30 11:19
 * @Created by Administrator
 */
@Service
@Transactional
@Slf4j
public class PrizeServiceImpl implements PrizeService {
    public static final String RED_PACKAGE_PRIZE = "RedPackageSendPrizeProcessor";
    public static final String POINT_PRIZE = "PointSendPrizeProcessor";
    public static final String TRIAL_FEE_PRIZE = "TrialFeeSendPrizeProcessor";
    public static final String BALANCE_PRIZE = "BalanceSendPrizeProcessor";
    public static final String FREEBIE_PRIZE = "FreebieSendPrizeProcessor";


    @Autowired
    private PrizeMapper prizeMapper;
    @Autowired
    private ProbabilityMapper probabilityMapper;
    @Autowired
    private RecordMapper recordMapper;

    @Override
    @Cacheable(value = "prize", key = "'prize_selectPage_'+#page+'_'+#size")
    public Pager<PrizeDto> selectPager(Integer page, Integer size) {
        //数据处理
        List<PrizeDto> result = new ArrayList<>();
        List<PrizeDto> result1 = prizeMapper.selectAll();
        long total = 0L;
        for (PrizeDto prizeDto : result1) {
            List<Probability> probabilities = probabilityMapper.selectByPrizeId(prizeDto.getPrizeId());
            total += probabilities.size();
            for (Probability probability : probabilities) {
                PrizeDto prizeDto1 = new PrizeDto();
                BeanUtils.copyProperties(prizeDto, prizeDto1);
                BeanUtils.copyProperties(probability, prizeDto1);
                result.add(prizeDto1);
            }
        }

        result = new ArrayList<>(result.subList((page - 1) * size > total ? Integer.valueOf(String.valueOf(total)):(page - 1) * size , ((page) * size) > total ? Integer.valueOf(String.valueOf(total)) : (page) * size));
        //构建分页参数
        Pager<PrizeDto> pager = new Pager<>();
        pager.setPage(page);
        pager.setSize(size);
        pager.setData(result);
        pager.setTotal(total);
        return pager;
    }

    @Override
    //@CachePut(value = "prize", key = "'prize_'+#prizeDto.getPrizeId()+'_'+#prizeDto.getUserCategory()")
//    @CacheEvict(value = "prize",key = "'prize_selectPage*'")
    @CacheEvict(value = "prize", allEntries = true)
    public boolean updatePrize(PrizeDto prizeDto) {
        if (prizeDto.getPrizePhaseAll() != null) {
            Probability probability = probabilityMapper.selectByPrizeIdAndUserCategory(prizeDto);
            if(probability == null){
                throw new BusinessException("更改的当前奖品概率对象找不到");
            }
            int prizePhase = prizeDto.getPrizePhaseAll() - probability.getPrizeDayMaxTimes();
            if (prizePhase < 0) {
                throw new BusinessException("奖品已抽中数量不能大于奖品总数量");
            }
            prizeDto.setPrizePhase(prizePhase);
        }
        if (prizeMapper.updateByPrizeId(prizeDto) <= 0) {
            throw new BusinessException("修改奖品异常");
        }
        if (probabilityMapper.updateByPrizeIdAndUserCateory(prizeDto) <= 0) {
            throw new BusinessException("修改奖品概率异常");
        }
        return true;
    }

    @Override
    //@CachePut(value = "prize", key = "'prize_'+#prizeDto.getPrizeId()+'_'+#prizeDto.getUserCategory()")
    @CacheEvict(value = "prize", key = "'prize_selectPage*'")
    public boolean addPrize(PrizeDto prizeDto) {
        //准备数据
        prizeDto.setPrizePhase(prizeDto.getPrizePhaseAll());
        prizeDto.setPrizeDayMaxTimes(0);

        Prize prize = prizeMapper.selectByPrizeName(prizeDto.getPrizeName());
        try {
            //添加奖品
            if (prize == null) {
                prizeMapper.addPrize(prizeDto);
            } else {
                prizeDto.setPrizeId(prize.getPrizeId());
            }
            //添加奖品概率
            probabilityMapper.addProbability(prizeDto);
        } catch (Exception e) {
            e.printStackTrace();
            if (e.getCause().toString().contains("Duplicate entry")) {
                throw new BusinessException("奖品名称已经被使用了或当前人员类别对应奖品概率已存在");
            } else {
                throw new SystemException("业务繁忙，请稍后重试");
            }
        }
        return true;
    }

//    @Override
//    @CacheEvict(value = "prize",allEntries = true)
///*    @CacheEvict(value = "prize",key = "'prize_selectPage'")*/
//    public boolean deletePrize(long[] ids) {
//        if (prizeMapper.deleteByPrizeId(ids) <= 0) {
//            throw new BusinessException("奖品删除异常");
//        }
//        if (probabilityMapper.deleteByPrizeId(ids) <= 0) {
//            throw new BusinessException("奖品概率删除异常");
//        }
//        return true;
//    }

    @Override
    @CacheEvict(value = "prize", allEntries = true)
    /*    @CacheEvict(value = "prize",key = "'prize_selectPage'")*/
    public boolean deletePrize(List<PrizeDto> prizeDtoList) {
        for (PrizeDto prizeDto : prizeDtoList) {
            //删除奖品概率
            if (probabilityMapper.deleteByPrizeIdAndUserCategory(prizeDto) <= 0) {
                throw new BusinessException("奖品概率删除异常: (奖品id: " + prizeDto.getPrizeId() + " 用户类别：" + prizeDto.getUserCategory() + ")");
            }
            //如果当前奖品id对应奖品概率数量为0则删除奖品和对应奖品中奖记录
            if (probabilityMapper.selectByPrizeId(prizeDto.getPrizeId()).size() == 0) {
                long[] ids = {prizeDto.getPrizeId()};
                if (prizeMapper.deleteByPrizeId(ids) <= 0) {
                    throw new BusinessException("奖品删除异常: (奖品id: " + prizeDto.getPrizeId() + " 用户类别：" + prizeDto.getUserCategory() + ")");
                }
                if (recordMapper.deleteByPrizeId(prizeDto.getPrizeId()) < 0) {
                    throw new BusinessException("中奖记录删除异常: (奖品id: " + prizeDto.getPrizeId() + " 用户类别：" + prizeDto.getUserCategory() + ")");
                }
            }
            //删除用户对应奖品缓存
            UserSession.removeAttribute("prize_" + prizeDto.getUserCategory());
        }
        return true;
    }

    @Override
    @Cacheable(value = "prize", key = "'prize_selectPage_'+#prizeDto.prizeName+'_'+#prizeDto.prizeType+'_'+#prizeDto.userCategory")
    public List<PrizeDto> selectLikeMatching(PrizeDto prizeDto) {
        //根据奖品名称、奖品类型匹配
        List<PrizeDto> result = new ArrayList<>();
        List<PrizeDto> prizeDtos = prizeMapper.selectLikeMatching(prizeDto);
        //根据人员类别模糊匹配
        if (prizeDto.getUserCategory() != null) {
            for (PrizeDto dto : prizeDtos) {
                dto.setUserCategory(prizeDto.getUserCategory());
                Probability probability = probabilityMapper.selectByPrizeIdAndUserCategory(dto);
                if (probability != null) {
                    BeanUtils.copyProperties(probability, dto);
                }
            }
        }

        for (PrizeDto dto : prizeDtos) {
            //当userCategory ！= null时 需要1对1处理数据
            if (prizeDto.getUserCategory() != null) {
                dto.setUserCategory(prizeDto.getUserCategory());
                Probability probability = probabilityMapper.selectByPrizeIdAndUserCategory(dto);
                if (probability != null) {
                    BeanUtils.copyProperties(probability, dto);
                    result.add(dto);
                }
            } else {
                //当userCategory= null时 需要1对多 处理数据
                List<Probability> probabilities = probabilityMapper.selectByPrizeId(dto.getPrizeId());
                for (Probability probability : probabilities) {
                    PrizeDto prizeDto1 = new PrizeDto();
                    BeanUtils.copyProperties(dto, prizeDto1);
                    BeanUtils.copyProperties(probability, prizeDto1);
                    result.add(prizeDto1);
                }
            }
        }
        return result;
    }

    @Override
    @Cacheable(value = "prize", key = "'prize_'+#prizeId+'_'+#userCategory")
    public PrizeDto selectById(long prizeId, String userCategory) {
        Prize prize = prizeMapper.selectByPrizeId(prizeId);
        if (prize == null) {
            throw new BusinessException("请传入正确的奖品id");
        }
        PrizeDto prizeDto = new PrizeDto();
        BeanUtils.copyProperties(prize, prizeDto);
        prizeDto.setUserCategory(userCategory);
        Probability probability = probabilityMapper.selectByPrizeIdAndUserCategory(prizeDto);
        if (probability == null) {
            log.info("查询奖品对应奖品概率对象异常[奖品id{},奖品名称{}]", prize.getPrizeId(), prizeDto.getPrizeName());
            return null;
        }
        BeanUtils.copyProperties(probability, prizeDto);
        return prizeDto;
    }

    @Override
    @Cacheable(value = "prize", key = "'prize_selectPage_prizeDto'+#user.userCategory")
    public List<PrizeDto> selectPrizeDtoByUser(PrizeDto prizeDto, User user) {
        //根据奖品名称、奖品类型匹配
        List<PrizeDto> result = new ArrayList<>();
        List<PrizeDto> prizeDtos = prizeMapper.selectLikeMatching(prizeDto);
        //根据人员类别模糊匹配
        if (prizeDto.getUserCategory() != null) {
            for (PrizeDto dto : prizeDtos) {
                dto.setUserCategory(prizeDto.getUserCategory());
                Probability probability = probabilityMapper.selectByPrizeIdAndUserCategory(dto);
                if (probability != null) {
                    BeanUtils.copyProperties(probability, dto);
                }
            }
        }

        for (PrizeDto dto : prizeDtos) {
            //当userCategory ！= null时 需要1对1处理数据
            if (prizeDto.getUserCategory() != null) {
                dto.setUserCategory(prizeDto.getUserCategory());
                Probability probability = probabilityMapper.selectByPrizeIdAndUserCategory(dto);
                if (probability != null) {
                    BeanUtils.copyProperties(probability, dto);
                    result.add(dto);
                }
            } else {
                //当userCategory= null时 需要1对多 处理数据
                List<Probability> probabilities = probabilityMapper.selectByPrizeId(dto.getPrizeId());
                for (Probability probability : probabilities) {
                    PrizeDto prizeDto1 = new PrizeDto();
                    BeanUtils.copyProperties(dto, prizeDto1);
                    BeanUtils.copyProperties(probability, prizeDto1);
                    result.add(prizeDto1);
                }
            }
        }
        //返回奖品数量不能超过8个
        if (result.size() >= 8) {
            result = new ArrayList<>(result.subList(0, 8));
        }
        return result;
    }

    @Override
    @Cacheable(value = "prize", key = "'prize_id_'+#prizeId")
    public Prize selectByPrizeId(long prizeId) {
        return prizeMapper.selectByPrizeId(prizeId);
    }
}
