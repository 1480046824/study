package com.yq;

import com.yq.config.AnnotationConfig;
import com.yq.service.BookService;
import org.springframework.beans.factory.annotation.Configurable;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import javax.security.auth.login.Configuration;

/**
 * 纯注解开发
 */
public class AnnotationDemo {
    public static void main(String[] args) {

    //创建容器
    ApplicationContext applicationContext= new AnnotationConfigApplicationContext(AnnotationConfig.class);
    //获取bean
        BookService bookService = applicationContext.getBean(BookService.class);
        bookService.save();
    }
}
