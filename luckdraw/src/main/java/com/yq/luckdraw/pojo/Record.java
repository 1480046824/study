package com.yq.luckdraw.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @Classname Record
 * @Description 奖品记录表
 * @Date 2023/10/27 16:56
 * @Created by Administrator
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Record implements Serializable {
    private static final long serialVersionUID = -8205629982988315646L;
    /**
     * 奖品记录id
     */
    private Long recordId;
    /**
     * 用户ID
     */
    private String userAccount;
    /**
     * 中奖用户手机号
     */
    private String iphoneNum;
    /**
     * 奖品ID
     */
    private Long prizeId;
    /**
     * 结果 1:中奖 2:未中奖
     */
    private Integer result;
    /**
     * 中奖日期（不包括时间）
     */
    private LocalDateTime daily;
    /**
     * 创建日期
     */
    private LocalDateTime createTime;
    /**
     * 修改日期
     */
    private LocalDateTime updateTime;

    public Record(String userAccount, String iphoneNum, Long prizeId,  LocalDateTime daily) {
        this.userAccount = userAccount;
        this.iphoneNum = iphoneNum;
        this.prizeId = prizeId;
        this.daily = daily;
    }
}
