package com.yq;

import org.junit.jupiter.api.Test;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class Demo {
    @Autowired
    private RabbitTemplate rabbitTemplate;

    /**
     * 发布订阅模型：广播
     */
    @Test
    public void sendMessage1(){
        rabbitTemplate.convertAndSend("exchange-fanout-inform","","fanout exchange ...");
    }
    /**
     * 发布订阅模型：路由
     */
    @Test
    public void sendMessage2(){
        rabbitTemplate.convertAndSend("exchange-direct-inform","directRouting","direct exchange ...");
    }
    /**
     * 发布订阅模型：主题
     */
    @Test
    public void sendMessage3(){
        rabbitTemplate.convertAndSend("exchange-topic-inform","topicRouting.#","topic exchange ...");
    }
}
