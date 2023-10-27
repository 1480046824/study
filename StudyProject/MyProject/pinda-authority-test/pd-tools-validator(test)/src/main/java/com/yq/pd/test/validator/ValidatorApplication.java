package com.yq.pd.test.validator;


import com.yq.pd.tools.validator.EnableFormValidator;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
//开启快速失败模式（自定义注解）
@EnableFormValidator
public class ValidatorApplication {
    public static void main(String[] args) {
        SpringApplication.run(ValidatorApplication.class,args);
    }
}
