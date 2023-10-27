package com.yq.pd.tools.dozer;


import com.github.dozermapper.core.Mapper;
import org.springframework.context.annotation.Bean;

/**
 * Dozer自动配置类
 */
public class DozerAutoConfiguration {
    @Bean
    public DozerUtils getDozerUtils(Mapper mapper){
        DozerUtils dozerUtils = new DozerUtils(mapper);
        return dozerUtils;
    }
}
