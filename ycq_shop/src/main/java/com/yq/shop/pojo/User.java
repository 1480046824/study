package com.yq.shop.pojo;

import com.yq.shop.utils.valid.AccountFormatValid;
import com.yq.shop.utils.valid.IdentityCardValid;
import com.yq.shop.utils.valid.group.AddGroup;
import com.yq.shop.utils.valid.group.SelectGroup;
import com.yq.shop.utils.valid.group.UpdateGroup;
import lombok.Data;

import javax.validation.constraints.*;
import java.sql.Timestamp;

/**
 * 用户类
 */
@Data
public class User {
    /**
     * 用户id
     */
    @NotNull(message = "用户id不为空",groups = {
            UpdateGroup.ValidateSequence.Validate1.class,
            UpdateGroup.infoValid5.Sequence.Validate1.class,
            UpdateGroup.infoValid4.Sequence.Validate1.class,
            UpdateGroup.infoValid1.Sequence.Validate1.class,})
    private Long userId;
    /**
     * 账号
     */
    @NotEmpty(message = "账号不能为null", groups = {
            AddGroup.ValidateSequence.Validate1.class,
            SelectGroup.ValidateSequence.Validate1.class,
            UpdateGroup.infoValid5.Sequence.Validate1.class,
            UpdateGroup.infoValid4.Sequence.Validate1.class,
            UpdateGroup.infoValid1.Sequence.Validate1.class,
            UpdateGroup.infoValid2.class,})
    @AccountFormatValid(message = "用户账号格式不正确", groups = {
            AddGroup.ValidateSequence.Validate2.class,
            SelectGroup.ValidateSequence.Validate2.class})
    private String userAccount;
    /**
     * 姓名
     */
    @NotNull(message = "姓名不能为null", groups = {
            AddGroup.ValidateSequence.Validate1.class,
            UpdateGroup.class,
            UpdateGroup.infoValid1.class,
            UpdateGroup.infoValid2.class,
            UpdateGroup.infoValid3.class,
            UpdateGroup.infoValid4.Sequence.Validate1.class,
            UpdateGroup.infoValid5.Sequence.Validate1.class
    })
    private String userName;
    /**
     * 设备号
     */
    @NotEmpty(message = "设备号不能为null", groups = { AddGroup.ValidateSequence.Validate1.class, UpdateGroup.ValidateSequence.Validate1.class})
    private String deviceNumber;
    /**
     * ip地址
     */
    @NotEmpty(message = "ip不能为null", groups = { AddGroup.ValidateSequence.Validate1.class,  UpdateGroup.ValidateSequence.Validate1.class,SelectGroup.class})
    private String ipAddr;
    /**
     * 邮箱
     */
    @NotEmpty(message = "邮箱不能为空",groups =  AddGroup.ValidateSequence.Validate1.class)
    @Pattern(message = "邮箱格式错误", groups =  AddGroup.ValidateSequence.Validate2.class, regexp = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")
    private String email;
    /**
     * 密码
     */
    @NotNull(message = "密码不能为null", groups = { AddGroup.ValidateSequence.Validate1.class, UpdateGroup.ValidateSequence.Validate1.class,SelectGroup.class})
    @Pattern(message = "密码格式错误", groups = {
            AddGroup.ValidateSequence.Validate2.class,
            UpdateGroup.ValidateSequence.Validate2.class,
            SelectGroup.class},
            regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{6,20}$")
    private String password;

    /**
     * 手机号
     */
    @NotEmpty(message = "手机号不能为空",groups = {AddGroup.ValidateSequence.Validate1.class,UpdateGroup.ValidateSequence.Validate1.class, UpdateGroup.infoValid5.Sequence.Validate1.class})
    @Pattern(message = "手机号格式错误", groups = { AddGroup.ValidateSequence.Validate2.class,
            UpdateGroup.ValidateSequence.Validate2.class,
            UpdateGroup.infoValid5.Sequence.Validate2.class,
            SelectGroup.class}, regexp = "^1\\d{10}$")
    private String iphoneNum;
    /**
     * 人员类别：1股份人员 2正式员工 3长期合作 4短期合作 5admin 6root
     */
    @NotNull(message = "人员类别不能为空",groups = {AddGroup.ValidateSequence.Validate1.class, UpdateGroup.ValidateSequence.Validate1.class,SelectGroup.class})
    @Min(message = "人员类别异常", groups = { AddGroup.ValidateSequence.Validate1.class, UpdateGroup.ValidateSequence.Validate2.class,SelectGroup.class},value = 1)
    @Max(message = "人员类别异常", groups = { AddGroup.ValidateSequence.Validate2.class,  UpdateGroup.ValidateSequence.Validate2.class,SelectGroup.class},value = 6)
    private Integer userCategory;
    /**
     * 图像
     */
    @NotEmpty(message = "用户图像不能为空",groups = UpdateGroup.ValidateSequence.Validate1.class)
    private String userImage;
    /**
     * 身份证
     */
    @NotEmpty(message = "身份证不能为空",groups = {
            UpdateGroup.ValidateSequence.Validate1.class,
            UpdateGroup.infoValid1.class,
            UpdateGroup.infoValid4.Sequence.Validate1.class,
            UpdateGroup.infoValid5.Sequence.Validate1.class,})
    @Pattern(message = "身份证格式错误", groups = { AddGroup.ValidateSequence.Validate1.class,
            UpdateGroup.ValidateSequence.Validate2.class,
            UpdateGroup.infoValid1.class,
            UpdateGroup.infoValid4.Sequence.Validate2.class,
            UpdateGroup.infoValid5.Sequence.Validate2.class,}, regexp = "^\\d{17}[0-9X]$")
    @IdentityCardValid(message = "身份证号错误", groups = {
            AddGroup.ValidateSequence.Validate2.class,
            UpdateGroup.ValidateSequence.Validate3.class,
            UpdateGroup.infoValid4.Sequence.Validate3.class,
            UpdateGroup.infoValid5.Sequence.Validate3.class,})
    private String identityCard;
    /**
     * 犯罪记录
     */
    @NotNull(message = "犯罪记录不能为空",groups = UpdateGroup.infoValid3.class)
    private Long criminalRecord;
    /**
     * 入职日期
     */
    @Past(message = "时间还未到达", groups = { AddGroup.ValidateSequence.Validate1.class,  UpdateGroup.ValidateSequence.Validate1.class})
    private Timestamp entryDate;
    /**
     * 银行卡号
     */
    @NotEmpty(message = "银行卡不为空",groups = {UpdateGroup.infoValid4.Sequence.Validate1.class})
    @Pattern(message = "银行卡号格式错误", groups = { AddGroup.ValidateSequence.Validate1.class, UpdateGroup.infoValid4.Sequence.Validate2.class, UpdateGroup.ValidateSequence.Validate1.class, UpdateGroup.infoValid1.class}, regexp = "^[0-9]{16,19}$")
    private String bankCardNumber;
}