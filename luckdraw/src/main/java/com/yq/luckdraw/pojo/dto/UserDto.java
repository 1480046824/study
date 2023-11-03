package com.yq.luckdraw.pojo.dto;

import com.yq.luckdraw.pojo.User;
import com.yq.luckdraw.utils.valid.group.AddGroup;
import com.yq.luckdraw.utils.valid.group.UpdateGroup;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.sql.Timestamp;

/**
 * @Classname UserDto
 * @Description
 * @Date 2023/11/1 17:35
 * @Created by Administrator
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class UserDto  extends User implements Serializable {
    //序列化版本号
    private final static long serialVersionUID = 1008611L;


    /**
     * 奖品id
     */
    @NotNull(message = "奖品id不能为空",groups = {UpdateGroup.ValidateSequence.Validate1.class,})
    private long prizeId;
    /**
     * 奖品名称
     */
    @NotBlank(message = "奖品名称不能为空",groups = {
            UpdateGroup.ValidateSequence.Validate1.class,
            AddGroup.ValidateSequence.Validate1.class,})
    private String prizeName;
    /**
     * 图片地址
     */
    @NotBlank(message = "图片地址不能为空",groups = {
            UpdateGroup.ValidateSequence.Validate1.class,
            AddGroup.ValidateSequence.Validate1.class,})
    private String prizeUrl;
    /**
     * 类型1:红包2:积分3:体验金4:4级奖品5:自定义
     */

    private Integer prizeType;
    /**
     * 状态:
     */
    private boolean prizeStatus;

    /**
     * 奖品类名
     */
    private String position;

    /**
     * 期数
     */
    @NotNull(message = "奖品期数不能为空",groups = {
            UpdateGroup.ValidateSequence.Validate1.class,
            AddGroup.ValidateSequence.Validate1.class,})
    private Integer prizePhase;
    /**
     * 创建日期
     */
    private Timestamp createTime;
    /**
     * 修改日期
     */
    private Timestamp updateTime;
}
