package com.yq.topic.common;

import org.springframework.amqp.core.ExchangeTypes;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class TopicExchangeListen {
    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "rabbitmqTopic.queue.id"),
            exchange =@Exchange(name = "exchange-topic-inform",type = ExchangeTypes.TOPIC),
            key = {"topicRouting.id.1239"}
    ))
    public void doMessage(String id){
        System.out.println(id);
    }
    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "rabbitmqTopic.queue.name"),
            exchange = @Exchange(name = "exchange-topic-inform",type = ExchangeTypes.TOPIC),
            key = {"topicRouting.ids.888"}
    ))
    public void doMessage2(String id){
        System.out.println(id+"------");
    }
}
