package com.yq.luckdraw.pojo.dto;

import com.yq.luckdraw.pojo.Prize;
import com.yq.luckdraw.utils.valid.group.AddGroup;
import com.yq.luckdraw.utils.valid.group.DeleteGroup;
import com.yq.luckdraw.utils.valid.group.UpdateGroup;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * @Classname PrizeDto
 * @Description 奖品与奖品概率dto
 * @Date 2023/10/30 10:08
 * @Created by Administrator
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class PrizeDto extends Prize implements Serializable {
    private static final long serialVersionUID = -6868102149944460072L;
    /**
     * 奖品概率id
     */
    private Long probabilityId;
    /**
     * 人员类别：1一级用户 2二级用户 3三级用户
     */
    @NotBlank(message = "人员类别不能为空",groups = {
            UpdateGroup.ValidateSequence.Validate1.class,
            DeleteGroup.ValidateSequence.Validate1.class,
    })
    @Pattern(message = "人员类别不正确",groups = { UpdateGroup.ValidateSequence.Validate2.class,},regexp = "^[1-3]$")
    private String userCategory;
    /**
     * 概率
     */
    @NotNull(message = "奖品概率不能为空",groups = {
            UpdateGroup.ValidateSequence.Validate1.class,
            AddGroup.ValidateSequence.Validate1.class,
    })
    private Float probability;

    /**
     *奖品剩余期数
     */
    private  Integer PrizePhase;

    /**
     * 该商品平台每天最多抽中的次数
     */
    private Integer prizeDayMaxTimes;
    /**
     * 每位用户每月最多抽中该商品的次数
     */
    private Integer userPrizeMonthMaxTimes;

    public PrizeDto() {
    }

    public PrizeDto(@NotNull(message = "奖品id不能为空", groups = {UpdateGroup.ValidateSequence.Validate1.class,}) long prizeId, @NotBlank(message = "奖品名称不能为空", groups = {
            UpdateGroup.ValidateSequence.Validate1.class,
            AddGroup.ValidateSequence.Validate1.class,}) String prizeName, @NotBlank(message = "图片地址不能为空", groups = {
            UpdateGroup.ValidateSequence.Validate1.class,
            AddGroup.ValidateSequence.Validate1.class,}) String prizeUrl, Integer prizeType, boolean prizeStatus, Integer position, @NotNull(message = "奖品期数不能为空", groups = {
            UpdateGroup.ValidateSequence.Validate1.class,
            AddGroup.ValidateSequence.Validate1.class,}) Integer prizePhase, LocalDateTime createTime, LocalDateTime updateTime) {
        super(prizeId, prizeName, prizeUrl, prizeType, prizeStatus, position, prizePhase, createTime, updateTime);
    }

    public PrizeDto(@NotBlank(message = "奖品名称不能为空", groups = {
            UpdateGroup.ValidateSequence.Validate1.class,
            AddGroup.ValidateSequence.Validate1.class,}) String prizeName, @NotBlank(message = "图片地址不能为空", groups = {
            UpdateGroup.ValidateSequence.Validate1.class,
            AddGroup.ValidateSequence.Validate1.class,}) String prizeUrl, Integer prizeType, boolean prizeStatus, Integer position, @NotNull(message = "奖品期数不能为空", groups = {
            UpdateGroup.ValidateSequence.Validate1.class,
            AddGroup.ValidateSequence.Validate1.class,}) Integer prizePhase, LocalDateTime createTime, LocalDateTime updateTime, Long probabilityId, @NotBlank(message = "人员类别不能为空", groups = {
            UpdateGroup.ValidateSequence.Validate1.class,
    }) String userCategory, @NotNull(message = "奖品概率不能为空", groups = {
            UpdateGroup.ValidateSequence.Validate1.class,
            AddGroup.ValidateSequence.Validate1.class,}) Float probability, Integer prizeDayMaxTimes, Integer userPrizeMonthMaxTimes) {
        super( prizeName, prizeUrl, prizeType, prizeStatus, position, prizePhase, createTime, updateTime);
        this.probabilityId = probabilityId;
        this.userCategory = userCategory;
        this.probability = probability;
        this.prizeDayMaxTimes = prizeDayMaxTimes;
        this.userPrizeMonthMaxTimes = userPrizeMonthMaxTimes;
    }
}
