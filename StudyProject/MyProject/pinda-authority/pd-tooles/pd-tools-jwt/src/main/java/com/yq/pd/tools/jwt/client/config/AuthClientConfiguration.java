package com.yq.pd.tools.jwt.client.config;

import com.yq.pd.tools.jwt.client.properties.AuthClientProperties;
import com.yq.pd.tools.jwt.client.utils.JwtTokenClientUtils;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;

/**
 * 客户端认证配置类
 */
@EnableConfigurationProperties(AuthClientProperties.class)
public class AuthClientConfiguration {
    @Bean
    public JwtTokenClientUtils jwtTokenClientUtils(AuthClientProperties authClientProperties){
        return new JwtTokenClientUtils(authClientProperties);
    }
}
