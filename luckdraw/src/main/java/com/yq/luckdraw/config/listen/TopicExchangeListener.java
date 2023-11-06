package com.yq.luckdraw.config.listen;

import com.yq.luckdraw.pojo.dto.UserDto;
import com.yq.luckdraw.pojo.pool.SendPrizeProcessorFactory;
import com.yq.luckdraw.pojo.pool.processor.SendPrizeProcessor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.ExchangeTypes;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.AsyncResult;
import org.springframework.stereotype.Component;

import java.util.concurrent.Future;

/**
 * @Classname TopicExchangeListener
 * @Description 消费消息
 * @Date 2023/11/1 17:01
 * @Created by Administrator
 */
@Component
@Slf4j
public class TopicExchangeListener {

    @Autowired
    private SendPrizeProcessorFactory sendPrizeProcessorFactory;
    /**
     * 奖品发放监听器
     * @param message 奖品对象
     */
    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "queue.topic.prize.give" ,durable = "true"),
            exchange = @Exchange(name = "exchange-topic-prize-give",type = ExchangeTypes.TOPIC),
            key = {"binding.topic.prize.#"}
    ))
    public Future<Boolean> doMessage(UserDto message){
        try {
            //根据奖品类型从工厂中获取奖品发放类
            SendPrizeProcessor sendPrizeProcessor = sendPrizeProcessorFactory.getSendPrizeProcessor(message);
            //发放奖品
            sendPrizeProcessor.send(message);
            return new AsyncResult<>(Boolean.TRUE);
        }catch (Exception e){
            //奖品发放失败则记录日志
            log.info("抽奖发放奖品出现异常",e);
            return new AsyncResult<>(Boolean.FALSE);
        }
    }
}
