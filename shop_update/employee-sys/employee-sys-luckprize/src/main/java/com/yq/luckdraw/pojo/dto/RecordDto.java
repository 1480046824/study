package com.yq.luckdraw.pojo.dto;

import com.yq.luckdraw.pojo.Record;
import lombok.Data;

import java.io.Serializable;

/**
 * @Classname RecordDto
 * @Description 奖品记录与奖品dto类
 * @Date 2023/11/23 10:53
 * @Created by Administrator
 */
@Data
public class RecordDto extends Record implements Serializable {
    private static final long serialVersionUID = 7035002897148164747L;

    /**
     * 奖品名称
     */
    private String prizeName;
}
