package com.yq.workqueue;

import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class Demo {
    @Autowired
    private RabbitTemplate rabbitTemplate;

    private final static String QUEUE_NAME = "workQueue";
    @Test
    public void sendMessage(){
        rabbitTemplate.convertAndSend(QUEUE_NAME,"work queue ...");
        System.out.println("...");
    }
}
