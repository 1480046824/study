package com.yq.pd.tools.jwt.server.config;

import com.yq.pd.tools.jwt.server.properties.AuthServerProperties;
import com.yq.pd.tools.jwt.server.utils.JwtTokenServerUtils;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

/**
 * 认证服务端配置类
 */
@EnableConfigurationProperties(AuthServerProperties.class)
public class AuthServerConfiguration {

    @Bean
    public JwtTokenServerUtils jwtTokenServerUtills(AuthServerProperties authServerProperties){
        return new JwtTokenServerUtils(authServerProperties);
    }
}
