package com.yq.pd.test.jwt;

import com.yq.pd.tools.jwt.server.EnableAuthServer;
import com.yq.pd.tools.user.annotation.EnableLoginArgResolver;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
//启用授权server
@EnableAuthServer
//启用用户参数自动注入
@EnableLoginArgResolver
public class JwtApplication {
    public static void main(String[] args) {
        SpringApplication.run(JwtApplication.class,args);
    }
}
