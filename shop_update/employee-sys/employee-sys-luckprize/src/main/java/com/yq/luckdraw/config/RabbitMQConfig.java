package com.yq.luckdraw.config;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.rabbit.retry.MessageRecoverer;
import org.springframework.amqp.rabbit.retry.RepublishMessageRecoverer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @Classname RabbitMQConfig
 * @Description rabbitMq配置类
 * @Date 2023/11/3 10:44
 * @Created by Administrator
 */
@Configuration
public class RabbitMQConfig {

    /**
     * 定义error队列、交换机 并绑定交换机
     * @return
     */
    @Bean
    public Queue errorQueue(){
        //使用QueueBuilder构建队列，durable就是持久化的
        return QueueBuilder.durable("queue.error").build();
    }
    @Bean
    public DirectExchange errorExchange(){
        //三个参数：交换机名称、是否持久化、当前没有queue与其绑定是否自动删除
        return new DirectExchange("exchange-direct-error",true,false);
    }
    @Bean
    public Binding binding(){
        return BindingBuilder.bind(errorQueue()).to(errorExchange()).with("error.inform");
    }
    /**
     * 定义RepublishMessageRecoverer:重试耗尽后，将失败消息投递到指定交换机
     */
    @Bean
    public MessageRecoverer republishMessageRecoverer(RabbitTemplate rabbitTemplate){
        return new RepublishMessageRecoverer(rabbitTemplate,"exchange-direct-error","error.inform");
    }
}
