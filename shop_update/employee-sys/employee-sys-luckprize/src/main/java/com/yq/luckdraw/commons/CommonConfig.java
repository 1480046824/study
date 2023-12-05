package com.yq.luckdraw.commons;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.core.ReturnedMessage;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.context.annotation.Configuration;
import sun.misc.Unsafe;

import java.lang.reflect.Field;

/**
 * @Classname CommonConfig
 * @Description 创建CommonConfig:配置ReturnCallback
 * @Date 2023/11/1 16:39
 * @Created by Administrator
 */
@Slf4j
@Configuration
public class CommonConfig implements ApplicationContextAware {
    @Override
    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        //获取rabbitTemplate
        RabbitTemplate rabbitTemplate = applicationContext.getBean(RabbitTemplate.class);
        //设置ReturnCallback
        rabbitTemplate.setReturnsCallback(new RabbitTemplate.ReturnsCallback() {
            @Override
            public void returnedMessage(ReturnedMessage mes) {
                log.info("消息发送失败,响应码{}，原因{},交换机{},路由键{},消息{}", mes.getReplyCode(), mes.getReplyText(), mes.getExchange(), mes.getRoutingKey(), mes.getMessage());
            }
        });
    }
}
