package com.yq.luckdraw.pojo;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @Classname Probability
 * @Description 奖品概率类
 * @Date 2023/10/27 16:56
 * @Created by Administrator
 */
@Data
public class Probability implements Serializable {
    private static final long serialVersionUID = 909302989790458564L;
    /**
     * 奖品概率id
     */
    private Long probabilityId;
    /**
     * 奖品ID
     */
    private Long prizeId;
    /**
     * 奖品期数
     */
    private Integer prizePhase;
    /**
     * 人员类别：1一级用户 2二级用户 3三级用户
     */
    private String userCategory;
    /**
     * 概率
     */
    private Float probability;
    /**
     * 该商品平台每天最多抽中的次数
     */
    private Integer prizeDayMaxTimes;
    /**
     * 每位用户每月最多抽中该商品的次数
     */
    private Integer userPrizeMonthMaxTimes;
    /**
     * 创建日期
     */
    private LocalDateTime createTime;
    /**
     * 修改日期
     */
    private LocalDateTime updateTime;
}
