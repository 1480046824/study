package com.yq.luckdraw.service;

import com.yq.luckdraw.pojo.Pager;
import com.yq.luckdraw.pojo.Record;
import com.yq.luckdraw.pojo.dto.RecordDto;

import java.time.LocalDate;
import java.util.List;

/**
 * @Classname RecordService
 * @Description
 * @Date 2023/11/20 16:27
 * @Created by Administrator
 */
public interface RecordService {

    /**
     * 分页展示奖品记录
     * @param page 当前页码数
     * @param size 当前每页条数
     * @return 返回分页对象
     */
    Pager selectPager(Integer page, Integer size);

    /**
     * 根据用户账号和中奖日期模糊查询
     * @param userAccount 用户账号
     * @param daily 中奖日期
     * @return 返回奖品记录集合
     */
    Pager<RecordDto> selectLikeMatching(String userAccount, LocalDate daily,Integer page,Integer size);

    /**
     *  批量删除中奖记录
     * @param ids 中奖记录id
     * @return true则删除成功，false则删除失败
     */
    boolean deleteByIds(long[] ids);


}
