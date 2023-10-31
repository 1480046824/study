package com.yq.luckdraw.pojo;

import lombok.Data;

import java.sql.Date;
import java.sql.Timestamp;

/**
 * @Classname Record
 * @Description 奖品记录表
 * @Date 2023/10/27 16:56
 * @Created by Administrator
 */
@Data
public class Record {
    /**
     * 奖品记录id
     */
    private Long recordId;

    /**
     * 用户ID
     */
    private Long userId;
    /**
     * 中奖用户手机号
     */
    private String memberMobile;
    /**
     * 奖品ID
     */
    private Long prizeId;
    /**
     * 结果 1:中奖 2:未中奖
     */
    private Integer result;
    /**
     * 中奖月份
     */
    private String month;
    /**
     * 中奖日期（不包括时间）
     */
    private Date daily;
    /**
     * 创建日期
     */
    private Timestamp createTime;
    /**
     * 修改日期
     */
    private Timestamp updateTime;
}
