package com.yq.direct.config;

import org.springframework.amqp.core.Binding;
import org.springframework.amqp.core.BindingBuilder;
import org.springframework.amqp.core.DirectExchange;
import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

    /*@Configuration*/
public class RabbitMQConfig {
    //定义队列
    @Bean
    public Queue queue(){
        return new Queue("rabbitmqDirect.queue.name");
    }
    //定义交换机
    @Bean
    public DirectExchange directExchange(){
        return new DirectExchange("exchange-direct-inform");
    }
    //将队列绑定到交换机
    @Bean
    public Binding binding(){
        return BindingBuilder.bind(queue()).to(directExchange()).with("directRouting");
    }
}
