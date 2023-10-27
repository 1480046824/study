package com.yq.pd.tools.log.event;

import com.yq.pd.tools.log.pojo.OptLogDTO;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.core.annotation.Order;
import org.springframework.scheduling.annotation.Async;

import java.util.function.Consumer;

/**
 * 事件监听者
 */
@Slf4j
@AllArgsConstructor
public class SysLogListener {
    private Consumer<OptLogDTO> consumer;

    /**
     * 监听SysLogEvent事件
     * @param event
     */
    //异步处理
    @Async
    @Order
    @EventListener(SysLogEvent.class)
    public void saveSysLog(SysLogEvent event) {
        OptLogDTO optLog = (OptLogDTO) event.getSource();
        //BaseContextHandler.setDatabase(database);
        consumer.accept(optLog);
    }
}
