package com.yq.luckdraw.service.impl;

import com.yq.luckdraw.mapper.PrizeMapper;
import com.yq.luckdraw.mapper.ProbabilityMapper;
import com.yq.luckdraw.pojo.Pager;
import com.yq.luckdraw.pojo.Prize;
import com.yq.luckdraw.pojo.Probability;
import com.yq.luckdraw.pojo.dto.PrizeDto;
import com.yq.luckdraw.service.PrizeService;
import com.yq.luckdraw.utils.exception.BusinessException;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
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
public class PrizeServiceImpl implements PrizeService {

    @Autowired
    private PrizeMapper prizeMapper;
    @Autowired
    private ProbabilityMapper probabilityMapper;

    @Override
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
                BeanUtils.copyProperties(prizeDto,prizeDto1);
                BeanUtils.copyProperties(probability,prizeDto1);
                result.add(prizeDto1);
            }
        }
        result = result.subList(((page - 1) * size), ((page) * size));
        //构建分页参数
        Pager<PrizeDto> pager = new Pager<>();
        pager.setPage(page);
        pager.setSize(size);
        pager.setData(result);
        pager.setTotal(total);
        return pager;
    }

    @Override
    public boolean updatePrize(PrizeDto prizeDto) {
        if(prizeMapper.updateByPrizeId(prizeDto)<=0){
            throw new BusinessException("修改奖品异常");
        }
       if(probabilityMapper.updateByPrizeIdAndUserCateory(prizeDto)<=0){
           throw new BusinessException("修改奖品概率异常");
       }
        return true;
    }

    @Override
    public boolean addPrize(PrizeDto prizeDto) {
        Prize prize = prizeMapper.selectByPrizeName(prizeDto.getPrizeName());
        //添加奖品
        if(prize == null){
            prizeMapper.addPrize(prizeDto);
        }else{
            prizeDto.setPrizeId(prize.getPrizeId());
        }
        //添加奖品概率
        probabilityMapper.addProbability(prizeDto);
        return true;
    }

    @Override
    public boolean deletePrize(long[] ids) {
        if(prizeMapper.deleteByPrizeId(ids)<=0){
            throw new BusinessException("奖品删除异常");
        }
        if(probabilityMapper.deleteByPrizeId(ids) <=0){
            throw new BusinessException("奖品概率删除异常");
        }
        return true;
    }

    @Override
    public List<PrizeDto> selectLikeMatching(PrizeDto prizeDto) {
        //根据奖品名称、奖品类型匹配
        List<PrizeDto> result = new ArrayList<>();
        List<PrizeDto> prizeDtos = prizeMapper.selectLikeMatching(prizeDto);
        //根据人员类别模糊匹配
        if(prizeDto.getUserCategory()!= null) {
            for (PrizeDto dto : prizeDtos) {
                dto.setUserCategory(prizeDto.getUserCategory());
                Probability probability = probabilityMapper.selectByPrizeIdAndUserCategory(dto);
                BeanUtils.copyProperties(probability, dto);
            }
        }

        for (PrizeDto dto : prizeDtos) {
            //当userCategory ！= null时 需要1对1处理数据
            if(prizeDto.getUserCategory()!= null) {
            dto.setUserCategory(prizeDto.getUserCategory());
            Probability probability = probabilityMapper.selectByPrizeIdAndUserCategory(dto);
            BeanUtils.copyProperties(probability, dto);
            result.add(dto);
            }else{
                //当userCategory= null时 需要1对多 处理数据
                List<Probability> probabilities = probabilityMapper.selectByPrizeId(dto.getPrizeId());
                for (Probability probability : probabilities) {
                    PrizeDto prizeDto1 = new PrizeDto();
                    BeanUtils.copyProperties(dto,prizeDto1);
                    BeanUtils.copyProperties(probability,prizeDto1);
                    result.add( prizeDto1);
                }
            }
        }
        return result;
    }
}
