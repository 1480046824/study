package com.xc.content;

import com.xc.base.execption.GlobalExceptionHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Import;

/**
 * @Classname ContentApplication
 * @Description
 * @Date 2023/11/30 16:19
 * @Created Administrator
 */
@Slf4j
@SpringBootApplication
@Import(GlobalExceptionHandler.class)
public class ContentApplication {
    public static void main(String[] args) {
        SpringApplication.run(ContentApplication.class,args);
    }
}
