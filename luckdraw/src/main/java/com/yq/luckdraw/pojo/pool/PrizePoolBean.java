package com.yq.luckdraw.pojo.pool;

import lombok.Data;

import java.io.Serializable;

/**
 * @Classname PrizePoolBean
 * @Description 池中的奖品bean
 * @Date 2023/10/31 15:31
 * @Created by Administrator
 */
@Data
public class PrizePoolBean implements Serializable {
    /**
     * 数据库中真实奖品的ID
     */
    private Long id;
    /**
     * 奖品的开始池值
     */
    private int begin;
    /**
     * 奖品的结束池值
     */
    private int end;
}
