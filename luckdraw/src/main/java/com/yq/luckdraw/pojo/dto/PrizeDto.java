package com.yq.luckdraw.pojo.dto;

import com.yq.luckdraw.pojo.Prize;
import com.yq.luckdraw.utils.valid.group.AddGroup;
import com.yq.luckdraw.utils.valid.group.UpdateGroup;
import lombok.Data;
import lombok.EqualsAndHashCode;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

/**
 * @Classname PrizeDto
 * @Description 奖品与奖品概率dto
 * @Date 2023/10/30 10:08
 * @Created by Administrator
 */
@Data
@EqualsAndHashCode(callSuper = false)
public class PrizeDto extends Prize {
    /**
     * 奖品概率id
     */
    private Long probabilityId;
    /**
     * 人员类别：1一级用户 2二级用户 3三级用户
     */
    @NotBlank(message = "人员类别不能为空",groups = {
            UpdateGroup.ValidateSequence.Validate1.class,
    })
    private String userCategory;
    /**
     * 概率
     */
    @NotNull(message = "奖品概率不能为空",groups = {
            UpdateGroup.ValidateSequence.Validate1.class,
            AddGroup.ValidateSequence.Validate1.class,})
    private Float probability;
    /**
     * 该商品平台每天最多抽中的次数
     */
    private Integer prizeDayMaxTimes;
    /**
     * 每位用户每月最多抽中该商品的次数
     */
    private Integer userPrizeMonthMaxTimes;

}
