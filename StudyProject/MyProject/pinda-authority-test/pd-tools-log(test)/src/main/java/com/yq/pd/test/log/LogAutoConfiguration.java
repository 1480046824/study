package com.yq.pd.test.log;

import com.yq.pd.test.log.service.LogService;
import com.yq.pd.tools.log.event.SysLogListener;
import com.yq.pd.tools.log.pojo.OptLogDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
public class LogAutoConfiguration {
    @Bean
    @ConditionalOnMissingBean
    //自动配置日志监听组件
    public SysLogListener sysLogListener(LogService logService){
        return new SysLogListener(optLogDTO -> logService.saveLog(optLogDTO));
    }
}
