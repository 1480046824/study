package com.yq.pd.tools.jwt.client.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;

import static com.yq.pd.tools.jwt.client.properties.AuthClientProperties.PREFIX;

/**
 *  客户端认证配置
 */
@ConfigurationProperties(prefix = PREFIX)
@Data
public class AuthClientProperties {
    public static final String PREFIX = "authentication";
    private TokenInfo user;

    @Data
    public static class TokenInfo {
        /**
         * 请求头名称
         */
        private String headerName;
        /**
         * 解密 网关使用
         */
        private String pubKey;
    }
}