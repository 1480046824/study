package com.yq.luckdraw.pojo;

import com.yq.luckdraw.utils.valid.group.AddGroup;
import com.yq.luckdraw.utils.valid.group.DeleteGroup;
import com.yq.luckdraw.utils.valid.group.UpdateGroup;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @Classname Prize
 * @Description 奖品类
 * @Date 2023/10/27 16:55
 * @Created by Administrator
 */
@Data
public class Prize implements Serializable {
    private static final long serialVersionUID = -6715037000622862106L;
    /**
     * 奖品id
     */
    @NotNull(message = "奖品id不能为空",groups = {UpdateGroup.ValidateSequence.Validate1.class, DeleteGroup.ValidateSequence.Validate1.class})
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
     * 位置
     */
    private Integer position;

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
    private LocalDateTime createTime;
    /**
     * 修改日期
     */
    private LocalDateTime updateTime;

    public Prize() {
    }

    public Prize(@NotBlank(message = "奖品名称不能为空", groups = {
            UpdateGroup.ValidateSequence.Validate1.class,
            AddGroup.ValidateSequence.Validate1.class,}) String prizeName, @NotBlank(message = "图片地址不能为空", groups = {
            UpdateGroup.ValidateSequence.Validate1.class,
            AddGroup.ValidateSequence.Validate1.class,}) String prizeUrl, Integer prizeType, boolean prizeStatus, Integer position, @NotNull(message = "奖品期数不能为空", groups = {
            UpdateGroup.ValidateSequence.Validate1.class,
            AddGroup.ValidateSequence.Validate1.class,}) Integer prizePhase, LocalDateTime createTime, LocalDateTime updateTime) {
        this.prizeName = prizeName;
        this.prizeUrl = prizeUrl;
        this.prizeType = prizeType;
        this.prizeStatus = prizeStatus;
        this.position = position;
        this.prizePhase = prizePhase;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }

    public Prize(@NotNull(message = "奖品id不能为空", groups = {UpdateGroup.ValidateSequence.Validate1.class,}) long prizeId, @NotBlank(message = "奖品名称不能为空", groups = {
            UpdateGroup.ValidateSequence.Validate1.class,
            AddGroup.ValidateSequence.Validate1.class,}) String prizeName, @NotBlank(message = "图片地址不能为空", groups = {
            UpdateGroup.ValidateSequence.Validate1.class,
            AddGroup.ValidateSequence.Validate1.class,}) String prizeUrl, Integer prizeType, boolean prizeStatus, Integer position, @NotNull(message = "奖品期数不能为空", groups = {
            UpdateGroup.ValidateSequence.Validate1.class,
            AddGroup.ValidateSequence.Validate1.class,}) Integer prizePhase, LocalDateTime createTime, LocalDateTime updateTime) {
        this.prizeId = prizeId;
        this.prizeName = prizeName;
        this.prizeUrl = prizeUrl;
        this.prizeType = prizeType;
        this.prizeStatus = prizeStatus;
        this.position = position;
        this.prizePhase = prizePhase;
        this.createTime = createTime;
        this.updateTime = updateTime;
    }
}
