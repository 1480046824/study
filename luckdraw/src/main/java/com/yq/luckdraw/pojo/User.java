package com.yq.luckdraw.pojo;

import com.yq.luckdraw.utils.valid.group.SelectGroup;
import com.yq.luckdraw.utils.valid.group.UpdateGroup;
import io.swagger.annotations.ApiModel;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.io.Serializable;

/**
 * @Classname User
 * @Description 用户表
 * @Date 2023/10/27 17:15
 * @Created by Administrator
 */
@Data
@ApiModel
public class User implements Serializable {
    //序列化版本号
    private final static long serialVersionUID = 1008611;

    /**
     * 用户id
     */
    @NotNull(message = "账号不能为空",groups = {SelectGroup.infoValid1.Sequence.Validate1.class})
    private Long userId;
    /**
     * 账号
     */
    @NotBlank(message = "账号不能为空",groups = {SelectGroup.ValidateSequence.Validate1.class, UpdateGroup.ValidateSequence.Validate1.class,})
    @Pattern(message = "用户账号格式错误",groups = {
            SelectGroup.ValidateSequence.Validate2.class,
            UpdateGroup.ValidateSequence.Validate2.class
    },regexp = "^[a-zA-Z0-9_-]{4,16}$")
    private String userAccount;
    /**
     * 姓名
     */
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
    @NotBlank(message = "账号密码不能为空",groups = {SelectGroup.ValidateSequence.Validate1.class,})
    @Pattern(message = "密码格式错误", groups = {
            SelectGroup.ValidateSequence.Validate2.class,},
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{6,20}$")
    private String password;
    /**
     * 手机号
     */
    @NotBlank(message = "手机号不能为空",groups = SelectGroup.infoValid1.Sequence.Validate1.class)
    private String iphoneNum;
    /**
     * 人员类别：1一级用户 2二级用户 3三级用户
     */
    @NotBlank(message = "人员类别不能为空",groups = {SelectGroup.infoValid1.Sequence.Validate1.class})
    private String userCategory;
    /**
     * 图像
     */
    private String userImage;
}
