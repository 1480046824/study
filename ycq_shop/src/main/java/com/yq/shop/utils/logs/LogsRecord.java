package com.yq.shop.utils.logs;


import com.yq.shop.mapper.LogsMapper;
import com.yq.shop.pojo.Logs;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 日志记录类
 */
@Component
public class LogsRecord  {

	@Autowired
	private LogsMapper logsMapper;
    

    /**
     * 记录日志
     */
    public  boolean addLogs(Logs logs) {
        return logsMapper.addLogs(logs) > 0;
    }

    

}
