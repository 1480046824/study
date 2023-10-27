package com.yq.orderservice.pojo;

import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("td_order")
public class Order {
    private Long id;    //主键
    private String number; //订单号
    private String status; //订单状态
    private Long userId; //用户id
}
