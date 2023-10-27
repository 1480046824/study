package com.yq.userservice.pojo;

import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("td_user")
public class User {
    private Long id; //主键
    private String name; //姓名
    private String phone; //手机
    private String sex; //性别
}
