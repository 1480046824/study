package com.yq.direct.common;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

/*@Component*/
public class DirectExchangeListener {
    @RabbitListener(queues = "rabbitmqDirect.queue.name")
    public void doMessage(String name){
        System.out.println(name);
    }
}
