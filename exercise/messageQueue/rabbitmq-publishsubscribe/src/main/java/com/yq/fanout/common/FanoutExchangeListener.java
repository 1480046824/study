package com.yq.fanout.common;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

/*@Component*/
public class FanoutExchangeListener {
    @RabbitListener(queues = "rabbitmqFanout.queue.id")
    public void doMessage(String id){
        System.out.println(id);
    }
}
