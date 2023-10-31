package com.yq.luckdraw.pojo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Classname User
 * @Description 用户表
 * @Date 2023/10/27 17:15
 * @Created by Administrator
 */
@Data
@ApiModel
public class User {
    /**
     * 用户id
     */
    @ApiModelProperty(value = "用户id", required = true)
    private Long userId;
    /**
     * 账号
     */
    @ApiModelProperty(value = " 账号", required = true)
    private String userAccount;
    /**
     * 姓名
     */
    @ApiModelProperty(value = "姓名", required = true)
    private String userName;
    /**
     * 设备号
     */
    private String deviceNumber;
    /**
     * ip地址
     */
    private String ipAddr;
    /**
     * 邮箱
     */
    private String email;
    /**
     * 密码
     */
    private String password;
    /**
     * 手机号
     */
    private String iphoneNum;
    /**
     * 人员类别：1一级用户 2二级用户 3三级用户
     */
    private String userCategory;
    /**
     * 图像
     */
    private String userImage;
}
