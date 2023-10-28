package com.yq.shop.mapper;


import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.yq.shop.pojo.Logs;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;

import java.util.List;

@Mapper
public interface LogsMapper extends BaseMapper<Logs> {
    /**
     * 记录日志
     * @param logs
     * @return
     */
    int addLogs(Logs logs);

    /**
     * 操作日志
     * @param logs
     * @return
     */
    int updateLogs(Logs logs);

    /**
     * 查询日志
     */
    List<Logs> selectLogs(Logs logs);

    /**
     * 删除日志
     */
    int removeLogs(Integer id);

}

