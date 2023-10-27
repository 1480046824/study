package com.yq.pd.tools.swagger2.pojo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

@Data
@ApiModel
public class Account {
    @ApiModelProperty("账户id")
    private String id;
    @ApiModelProperty("账户名称")
    private String username;
    @ApiModelProperty(value = "账户密码",allowEmptyValue = true)
    private String password;
}
