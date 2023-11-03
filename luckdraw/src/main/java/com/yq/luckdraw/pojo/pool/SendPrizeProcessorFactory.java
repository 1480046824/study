package com.yq.luckdraw.pojo.pool;

import com.yq.luckdraw.pojo.dto.UserDto;
import com.yq.luckdraw.pojo.pool.processor.*;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

/**
 * @Classname SendPrizeProcessorFactory
 * @Description 奖品发放工厂类
 * @Date 2023/11/1 17:09
 * @Created by Administrator
 */
@Component
public class SendPrizeProcessorFactory implements ApplicationContextAware {
    private ApplicationContext applicationContext;

    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        this.applicationContext = applicationContext;
    }

    /**
     * 获取奖品发放处理器
     * @param userDto 用户dto对象
     * @return 返回奖品发放处理器
     */
    public SendPrizeProcessor getSendPrizeProcessor(UserDto userDto){
        Integer prizeType = userDto.getPrizeType();
        if(prizeType == null || "".equals(prizeType)){
            return null;
        }
        //根据奖品类别选择对应的奖品发放处理器
        Class<? extends SendPrizeProcessor> processorClass = FreebieSendPrizeProcessor.class;
        switch (prizeType){
            case 1 : processorClass = RedPackageSendPrizeProcessor.class;break;
            case 2 : processorClass = PointSendPrizeProcessor.class;break;
            case 3 : processorClass = TrialFeeSendPrizeProcessor.class;break;
            case 4 : processorClass = BalanceSendPrizeProcessor.class;break;
            case 5 : processorClass = FreebieSendPrizeProcessor.class;break;
         }
        SendPrizeProcessor processor = applicationContext.getBean(processorClass);
        if(processor == null){
            throw new RuntimeException("没有找到名称为【" + userDto.getPrizeName() + "】的发送奖品处理器");
        }
        return processor;
    }
}
