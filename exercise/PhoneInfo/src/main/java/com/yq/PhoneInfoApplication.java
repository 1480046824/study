package com.yq;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
//开启声明式事务
@EnableTransactionManagement
public class PhoneInfoApplication {
    public static void main(String[] args) {
        SpringApplication.run(PhoneInfoApplication.class,args);
    }
}
