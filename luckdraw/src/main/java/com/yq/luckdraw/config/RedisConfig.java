package com.yq.luckdraw.config;

import com.yq.luckdraw.commons.RedisCacheManagerDecorator;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.cache.RedisCacheConfiguration;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;

import java.util.HashMap;
import java.util.HashSet;

/**
 * @Classname RedisConfig
 * @Description redis配置类
 * @Date 2023/11/7 13:46
 * @Created by Administrator
 */
@Configuration
//开启缓存
@EnableCaching
public class RedisConfig {

        @Bean
        public CacheManager cacheManager(RedisConnectionFactory factory){
            RedisCacheConfiguration config = RedisCacheConfiguration.defaultCacheConfig();
            HashSet<String> cacheNames = new HashSet<>();
            HashMap<String, RedisCacheConfiguration> configMap = new HashMap<>();

            //自定义配置
            RedisCacheManager cacheManager = RedisCacheManager.builder(factory).initialCacheNames(cacheNames).withInitialCacheConfigurations(configMap).build();
            //装饰RedisCacheManager
            return RedisCacheManagerDecorator.decorate(cacheManager);
        }

}
