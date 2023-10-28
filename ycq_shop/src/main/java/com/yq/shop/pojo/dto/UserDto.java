package com.yq.shop.pojo.dto;

import com.yq.shop.pojo.User;
import com.yq.shop.utils.valid.group.UpdateGroup;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;

/**
 * 用户与用户学历类
 */
@Data
public class UserDto extends User {
    /**
     * 用户学历id
     */

    private Long educationId;
    /**
     * 用户的学位信息
     */
    @NotEmpty(message = "学位信息不能为空",groups = {UpdateGroup.infoValid2.class})
    private String degree;
    /**
     * 用户的专业信息
     */
    private String major;
    /**
     * 毕业院校
     */
    @NotEmpty(message = "毕业院校不能为空",groups = {UpdateGroup.infoValid2.class})
    private String university;
    /**
     * 毕业年份
     */
    @NotEmpty(message = "毕业年份不能为空",groups = {UpdateGroup.infoValid2.class})
    private String graduationYear;
    /**
     * 手机验证码
     */
    @NotEmpty(message = "验证码不能为空",groups = {UpdateGroup.infoValid5.class,UpdateGroup.ValidateSequence.Validate1.class})
    @Pattern(message = "验证码格式错误",groups = {UpdateGroup.infoValid5.class,UpdateGroup.ValidateSequence.Validate1.class},regexp = "^[0-9]{4}$")
    private String code;
}
