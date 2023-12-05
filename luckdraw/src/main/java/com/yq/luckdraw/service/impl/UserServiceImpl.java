package com.yq.luckdraw.service.impl;

import com.yq.luckdraw.mapper.*;
import com.yq.luckdraw.pojo.*;
import com.yq.luckdraw.pojo.dto.PrizeDto;
import com.yq.luckdraw.pojo.dto.UserDto;
import com.yq.luckdraw.pojo.pool.PrizePoolBean;
import com.yq.luckdraw.service.UserService;
import com.yq.luckdraw.utils.AutoLogout;
import com.yq.luckdraw.utils.UserSession;
import com.yq.luckdraw.utils.exception.BusinessException;
import com.yq.luckdraw.utils.exception.SystemException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.concurrent.SuccessCallback;

import javax.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @Classname UserServiceImpl
 * @Description
 * @Date 2023/10/31 11:01
 * @Created by Administrator
 */
@Service
@Slf4j
@Transactional
public class UserServiceImpl implements UserService {
    //权限类别
    public  static final Long EXECUTE_AUTH_CLASS = 1L;
    public  static final Long GIVE_AUTH_CLASS = 2L;
    public  static final Long EXECUTE_AND_GIVE_AUTH_CLASS = 3L;

    @Autowired
    private UserMapper userMapper;
    @Autowired
    private PrizeMapper prizeMapper;
    @Autowired
    private ProbabilityMapper probabilityMapper;
    @Autowired
    private RecordMapper recordMapper;
    @Autowired
    private RabbitTemplate rabbitTemplate;
    @Autowired
    private AuthMapper authMapper;
    @Autowired
    private UserAuthMapper userAuthMapper;
    @Autowired
    private UserServiceImpl userService;

    @Override
    @CacheEvict(value = "user",allEntries = true)
    public boolean login(User user, HttpServletRequest request) {
        //先判断是否是新用户，是则自动注册，不是则验证密码是否正确
        User newUser = userMapper.selectByAccount(user);
        if (newUser == null) {
            //添加权限
            if (!userService.addUserAuth(user.getUserAccount(),1)) {
                throw new BusinessException(user.getUserAccount() + "新用户权限添加异常");
            }
            //添加用户
            if (userMapper.addUser(user) <= 0) {
                throw new BusinessException(user.getUserAccount() + "新用户注册异常");
            }
        } else {
            //验证密码
            if (!user.getPassword().equals(newUser.getPassword())) {
                throw new BusinessException(user.getUserAccount() + "用户账号错误或密码错误");
            }
        }
        //保存session
        UserSession.setAttribute(user.getUserAccount(), user);

        //开启自动退出
        AutoLogout.autoLogout(user);
        return true;
    }

    /**
     * 添加用户权限
     *
     * @param userAccount 用户账号
     * @param authClass 权限类别：1普通用户权限 2admin权限 3root权限
     * @return true则添加成功，false则添加失败
     */
    public boolean addUserAuth(String userAccount,Integer authClass) {
        List<Auth> authList = authMapper.selectLessAuthClass(authClass);
        int result = 0;
        for (Auth auth : authList) {
            result += userAuthMapper.addUserAuth(new UserAuth(null,userAccount,auth.getAuthId(),EXECUTE_AUTH_CLASS));
        }
        return result >= authList.size();
    }


    @Override
    @CacheEvict(value = "user", allEntries = true)
    public boolean updateByUserAccount(User user) {
        //更新权限
        if (user.getUserCategory() != null) {
            //删除原本权限
            if (userAuthMapper.deleteByUserAccount(user.getUserAccount()) < 0) {
                throw new BusinessException(user.getUserAccount() + "删除旧权限异常");
            }
            ;
            if (user.getUserCategory().equals("1") || user.getUserCategory().equals("2") ||  user.getUserCategory().equals("3")) {
                //添加普通用户权限
                if (!userService.addUserAuth(user.getUserAccount(),1)) {
                    throw new BusinessException(user.getUserAccount() + "用户权限添加异常");
                }
            } else if(user.getUserCategory().equals("4")){
                //添加管理员权限
                if (!userService.addUserAuth(user.getUserAccount(),2)) {
                    throw new BusinessException(user.getUserAccount() + "用户权限添加异常");
                }
            }else{
                //添加root权限
                if (!userService.addUserAuth(user.getUserAccount(),3)) {
                    throw new BusinessException(user.getUserAccount() + "用户权限添加异常");
                }
            }
        }
        //更新用户
        boolean result = false;
        try {
            result = userMapper.updateByUserAccount(user) > 0;
        } catch (RuntimeException e) {
            e.printStackTrace();
            if (e.getCause().toString().contains("Duplicate entry")) {
                throw new BusinessException(user.getUserAccount() + "用户id或者用户账号已存在");
            } else {
                throw new SystemException("业务繁忙，请稍后重试");
            }
        }
        //更新session
        if (user.getPassword() != null) {
            UserSession.setAttribute(user.getUserAccount(), user);
        }
        if (!result) {
            throw new BusinessException(user.getUserAccount() + "用户更新失败");
        }
        return result;
    }

    @Override
    @CacheEvict(value = "prize", allEntries = true)
    public Prize luckDraw(User user) {
        //根据用户类别选择奖池
        List<Probability> probabilities = choosePrizePool(user);
        //抽奖
        PrizePoolBean prizePoolBean = choosePrize(probabilities);
        if (prizePoolBean == null) {
            throw new BusinessException("来晚了，奖品已经抽完了！");
        }
        //记录中奖记录
        recordMapper.addRecord(new Record(user.getUserAccount(), user.getIphoneNum(), prizePoolBean.getId(), LocalDate.now().atStartOfDay()));
        //更新奖品数量
        PrizeDto prizeDto = new PrizeDto();
        prizeDto.setPrizeId(prizePoolBean.getId());
        prizeDto.setUserCategory(user.getUserCategory());
        Prize prize = prizeMapper.selectByPrizeId(prizePoolBean.getId());
        Probability probability = probabilityMapper.selectByPrizeIdAndUserCategory(prizeDto);
        prizeDto.setPrizePhase(probability.getPrizePhase() - 1);
        prizeDto.setPrizeDayMaxTimes(probability.getPrizeDayMaxTimes() + 1);
//        prizeMapper.updateByPrizeId(prizeDto);
        probabilityMapper.updateByPrizeIdAndUserCateory(prizeDto);
        //更新缓存的对应用户所有奖品
        List<PrizeDto> attribute = (List<PrizeDto>) UserSession.getAttribute("prize_"+ user.getUserCategory());
        for (PrizeDto prizeDto1 : attribute) {
            if ((prizeDto1.getUserCategory().equals(prizeDto.getUserCategory())) && (prizeDto1.getPrizeId() == prizeDto.getPrizeId())) {
                prizeDto1.setPrizePhase(probability.getPrizePhase() - 1);
                prizeDto1.setPrizeDayMaxTimes(probability.getPrizeDayMaxTimes() + 1);
                break;
            }
        }
        UserSession.setAttribute("prize_" + user.getUserAccount() + "_" + user.getUserCategory(), attribute);

        //异步奖品发放
        //消息体
        UserDto message = new UserDto();
        BeanUtils.copyProperties(user, message);
        BeanUtils.copyProperties(prize, message);
        //指定消息ID
        CorrelationData correlationData = new CorrelationData(UUID.randomUUID().toString());
        //指定消息ConfirmCallback
        correlationData.getFuture().addCallback(
                new SuccessCallback<CorrelationData.Confirm>() {
                    @Override
                    public void onSuccess(CorrelationData.Confirm result) {
                        if (result.isAck()) {
                            //ack 消息发送成功
                            log.info("消息发送成功,ID:{}", correlationData.getId());
                        } else {
                            //nack 消息发送失败
                            log.info("消息发送失败，ID: {}", correlationData.getId(), result.getReason());
                        }
                    }
                },
                ex -> log.error("消息发送异常，ID: {},原因：{}", correlationData.getId(), ex.getCause())
        );
        //发送消息
        rabbitTemplate.convertAndSend("exchange-topic-prize-give", "binding.topic.prize.give", message, correlationData);
        return prize;
    }

    /**
     * 选择奖池
     *
     * @param user 用户对象
     * @return 返回奖品概率对象集合
     */

    private List<Probability> choosePrizePool(User user) {
        //先查询缓存的对应用户所有奖品如果没有则抛异常
        Object attribute = UserSession.getAttribute("prize_" + user.getUserCategory());
        if (attribute != null) {
            List<Probability> probabilities = new ArrayList<>();
            try {
                List<PrizeDto> prizeDtos = (List<PrizeDto>) attribute;
                for (PrizeDto prizeDto : prizeDtos) {
                    Probability probability = new Probability();
                    BeanUtils.copyProperties(prizeDto, probability);
                    probabilities.add(probability);
                }
                probabilities = probabilities.stream().filter(probability -> probability.getPrizePhase() > 0).collect(Collectors.toList());
            } catch (RuntimeException e) {
                e.printStackTrace();
                throw new BusinessException("当前用户对应某个可抽奖奖品为null");
            }
            if (probabilities.size() == 0) {
                throw new BusinessException("当前用户对应可抽奖奖品总数量为0");
            }
            return probabilities;
        } else {
            log.info("用户账号查询对应所有奖品还未缓存:{}", user.getUserAccount());
            if (true) {
                throw new BusinessException("用户账号查询对应所有奖品缓存异常");
            }
        }
        //根据用户类别查询奖品概率
        PrizeDto prizeDto = new PrizeDto();
        prizeDto.setUserCategory(user.getUserCategory());
        List<Probability> probabilities = probabilityMapper.selectByUserCategory(prizeDto);
        probabilities = probabilities.stream().filter(probability -> probability.getPrizePhase() > 0).collect(Collectors.toList());
        return probabilities;
    }

    /**
     * 获取奖品
     *
     * @param probabilities 奖池集合
     * @return 抽到奖品则返回奖品池对象（PrizePoolBean），没有抽到奖品则返回null
     */
    private PrizePoolBean choosePrize(List<Probability> probabilities) {
        //获取总的奖品池值
        int total = 0;

        List<PrizePoolBean> poolBeanList = new ArrayList<>();
        for (Probability probability : probabilities) {
            //组装奖品池奖品
            PrizePoolBean prizePoolBean = new PrizePoolBean();
            prizePoolBean.setId(probability.getPrizeId());
            prizePoolBean.setBegin(total);
            total += (probability.getProbability() * 100);
            prizePoolBean.setEnd(total);
            poolBeanList.add(prizePoolBean);
        }

        //获取随机数
        Random rand = new Random();
        int random = rand.nextInt(total + 1);

        //循环比较奖品池区间
        for (PrizePoolBean prizePoolBean : poolBeanList) {
            if (random >= prizePoolBean.getBegin() && random < prizePoolBean.getEnd()) {
                return prizePoolBean;
            }
        }
        return null;
    }


    @Override
    @Cacheable(value = "user", key = "'user_'+#userAccount")
    public User selectByUserAccount(String userAccount) {
        User user = new User();
        user.setUserAccount(userAccount);
        User result = userMapper.selectByAccount(user);
        if (result == null) {
            throw new BusinessException("根据用户账号查询用户失败");
        }
        return result;
    }

    @Override
    @Cacheable(value = "user", key = "'user_'+#page+'_'+#size")
    public Pager selectPager(Integer page, Integer size) {
        //构建查询参数
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("page", (page - 1) * size);
        params.put("size", size);

        List<User> list = userMapper.selectPager(params);

        //构建分页参数
        Pager<User> pager = new Pager<>();
        pager.setPage(page);
        pager.setSize(list.size());
        pager.setData(list);
        pager.setTotal(userMapper.selectAllCount());
        return pager;
    }

    @Override
    @Cacheable(value = "user", key = "'user_'+#userName+'_'+#userCategory")
    public List<User> selectLikeMatching(String userName, String userCategory) {

        return userMapper.selectLikeMatching(userName, userCategory);
    }

    @Override
    @CacheEvict(value = "user", allEntries = true)
    public boolean deleteByIds(long[] ids) {
        //删除权限
        for (long id : ids) {
            User user = userMapper.selectById(id);
            if(user == null){
                throw new BusinessException("当前用户id: "+id+"不存在，删除失败");
            }
            if (userAuthMapper.deleteByUserAccount(user.getUserAccount()) <= 0) {
                throw new BusinessException("用户权限删除失败(用户id:" + id + ")");
            }
        }
        //删除用户
        if (userMapper.deleteByIds(ids) < ids.length) {
            throw new BusinessException("用户批量删除失败");
        }
        return true;
    }
}
