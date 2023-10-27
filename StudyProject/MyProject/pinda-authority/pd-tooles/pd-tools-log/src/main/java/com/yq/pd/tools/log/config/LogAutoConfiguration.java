package com.yq.pd.tools.log.config;

import com.yq.pd.tools.log.aspect.SysLogAspect;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.autoconfigure.condition.ConditionalOnWebApplication;
import org.springframework.context.annotation.Bean;

/**
 * 日志自动配置类
 */
@AutoConfiguration
@ConditionalOnWebApplication
@ConditionalOnProperty(name = "pinda.log.enabled",havingValue = "true",matchIfMissing = true)
public class LogAutoConfiguration {
    @Bean
    public SysLogAspect sysLogAspect(){
        return new SysLogAspect();
    }
}
