package com.yq.luckdraw.service.impl;

import com.yq.luckdraw.mapper.PrizeMapper;
import com.yq.luckdraw.mapper.ProbabilityMapper;
import com.yq.luckdraw.mapper.RecordMapper;
import com.yq.luckdraw.mapper.UserMapper;
import com.yq.luckdraw.pojo.Prize;
import com.yq.luckdraw.pojo.Probability;
import com.yq.luckdraw.pojo.Record;
import com.yq.luckdraw.pojo.User;
import com.yq.luckdraw.pojo.dto.PrizeDto;
import com.yq.luckdraw.pojo.dto.UserDto;
import com.yq.luckdraw.pojo.pool.PrizePoolBean;
import com.yq.luckdraw.service.UserService;
import com.yq.luckdraw.utils.UserSession;
import com.yq.luckdraw.utils.exception.BusinessException;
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
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.UUID;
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

    @Override
    public boolean login(User user, HttpServletRequest request) {
        //先判断是否是新用户，是则自动注册，不是则验证密码是否正确
        User newUser = userMapper.selectByAccount(user);
        if (newUser == null) {
            if (userMapper.addUser(user) <= 0) {
                throw new BusinessException("新用户注册异常");
            }
        } else {
            //验证密码
            if (!user.getPassword().equals(newUser.getPassword())) {
                throw new BusinessException("用户账号错误或密码错误");
            }
        }
        //保存session
        UserSession.setAttribute(user.getUserAccount(), user);
        return true;
    }

    @Override
    @CacheEvict(value = "user",key = "'user_'+#user.userAccount")
    public boolean updateByUserAccount(User user) {
        //更新用户
        if (userMapper.updateByUserAccount(user) <= 0) {
            throw new BusinessException("更新用户异常");
        }
        //更新session
        if (user.getPassword() != null) {
            UserSession.setAttribute(user.getUserAccount(), user);
        }
        return true;
    }

    @Override
    public Prize luckDraw(User user) {
        //根据用户类别选择奖池
        List<Probability> probabilities = choosePrizePool(user.getUserCategory());
        //抽奖
        PrizePoolBean prizePoolBean = choosePrize(probabilities);
        if(prizePoolBean == null){
            throw new BusinessException("来晚了，奖品已经抽完了！");
        }
        //记录中奖记录
        recordMapper.addRecord(new Record(user.getUserId(),user.getIphoneNum(),prizePoolBean.getId(),new Timestamp(System.currentTimeMillis ())));
        //更新奖品数量
        PrizeDto prizeDto = new PrizeDto();
        prizeDto.setPrizeId(prizePoolBean.getId());
        Prize prize = prizeMapper.selectByPrizeId(prizePoolBean.getId());
        prizeDto.setPrizePhase(prize.getPrizePhase() - 1);
        prizeMapper.updateByPrizeId(prizeDto);
        probabilityMapper.updateByPrizeIdAndUserCateory(prizeDto);

        //异步奖品发放
        //消息体
        UserDto message = new UserDto();
        BeanUtils.copyProperties(user,message);
        BeanUtils.copyProperties(prize,message);
        //指定消息ID
        CorrelationData correlationData = new CorrelationData(UUID.randomUUID().toString());
        //指定消息ConfirmCallback
        correlationData.getFuture().addCallback(
                new SuccessCallback<CorrelationData.Confirm>() {
                    @Override
                    public void onSuccess(CorrelationData.Confirm result) {
                        if(result.isAck()){
                            //ack 消息发送成功
                            log.info("消息发送成功,ID:{}",correlationData.getId());
                        }else{
                            //nack 消息发送失败
                            log.info("消息发送失败，ID: {}",correlationData.getId(),result.getReason());
                        }
                    }
                },
                ex -> log.error("消息发送异常，ID: {},原因：{}",correlationData.getId(),ex.getCause())
        );
        //发送消息
        rabbitTemplate.convertAndSend("exchange-topic-prize-give","binding.topic.prize.give",message,correlationData);
        return prize;
    }

    /**
     * 选择奖池
     * @param userCategory 用户类别
     * @return 返回奖品概率对象集合
     */
    private List<Probability> choosePrizePool(String userCategory) {
        //根据用户类别查询奖品概率
        PrizeDto prizeDto = new PrizeDto();
        prizeDto.setUserCategory(userCategory);
        List<Probability> probabilities = probabilityMapper.selectByUserCategory(prizeDto);
        probabilities = probabilities.stream().filter(probability -> probability.getPrizePhase() > 0).collect(Collectors.toList());
        return  probabilities;
    }

    /**
     * 获取奖品
     * @param probabilities 奖池集合
     * @return 抽到奖品则返回奖品池对象（PrizePoolBean），没有抽到奖品则返回null
     */
    private PrizePoolBean choosePrize(List<Probability> probabilities){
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
        Random rand=new Random();
        int random=rand.nextInt(total+1);

        //循环比较奖品池区间
        for(PrizePoolBean prizePoolBean : poolBeanList){
            if(random >= prizePoolBean.getBegin() && random < prizePoolBean.getEnd()){
                return prizePoolBean;
            }
        }
        return null;
    }


    @Override
    @Cacheable(value= "user" ,key = "'user_'+#userAccount")
    public User selectByUserAccount(String userAccount) {
        User user = new User();
        user.setUserAccount(userAccount);
        User result = userMapper.selectByAccount(user);
        if(result == null){
            throw new BusinessException("根据用户账号查询用户失败");
        }
        return result;
    }
}
