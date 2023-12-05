package com.yq.luckdraw.mapper;

import com.yq.luckdraw.pojo.Record;
import com.yq.luckdraw.pojo.dto.RecordDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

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

    /**
     * 分页展示奖品记录
     * @param param 分页参数
     * @return 返回统一结果处理类
     */
    List<RecordDto> selectPager(Map<String,Object> param);

    /**
     * 查询luck_draw_record表总条数
     * @return 返回uck_draw_record表总条数
     */
    long selectAllCount();

    /**
     * 根据用户账号和中奖日期模糊查询
     * @param userAccount 用户账号
     * @param daily 中将日期
     * @return 返回中获记录对象
     */
    List<RecordDto> selectLikeMatching(@Param("userAccount")String userAccount,@Param("daily") LocalDate daily,@Param("page") Integer page,@Param("size") Integer size);

    /**
     * 根据用户账号和中奖日期模糊查询luck_draw_record表条数
     * @return 返回uck_draw_record表条数
     */
    long selectCountByLikeMatching(@Param("userAccount")String userAccount,@Param("daily") LocalDate daily);

    /**
     *  批量删除中奖记录
     * @param ids 中奖记录id
     * @return 返回luck_draw_record表条数改变
     */
    int deleteByIds(long[] ids);

    /**
     * 根据奖品id删除中奖记录
     * @param prizeId 奖品id
     * @return 返回luck_draw_record表条数改变
     */
    int deleteByPrizeId(long prizeId);
}
