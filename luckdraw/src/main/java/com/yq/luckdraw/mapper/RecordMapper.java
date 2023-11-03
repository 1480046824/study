package com.yq.luckdraw.mapper;

import com.yq.luckdraw.pojo.Record;
import org.apache.ibatis.annotations.Mapper;

/**
 * @Classname RecordMapper
 * @Description
 * @Date 2023/10/31 16:06
 * @Created by Administrator
 */
@Mapper
public interface RecordMapper {
    /**
     * 添加中奖记录
     * @param record 中奖记录对像
     * @return 返回luck_draw_record表条数改变
     */
    int addRecord(Record record);
}
