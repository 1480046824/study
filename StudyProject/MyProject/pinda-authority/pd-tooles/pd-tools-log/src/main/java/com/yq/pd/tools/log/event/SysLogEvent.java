package com.yq.pd.tools.log.event;

import com.yq.pd.tools.log.pojo.OptLogDTO;
import org.springframework.context.ApplicationEvent;

/**
 * 定义日志操作事件
 */
public class SysLogEvent extends ApplicationEvent {

    public SysLogEvent(OptLogDTO optLogDto) {
        super(optLogDto);
    }
}
