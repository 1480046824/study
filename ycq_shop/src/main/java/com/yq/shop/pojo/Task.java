package com.yq.shop.pojo;

import com.yq.shop.utils.valid.group.AddGroup;
import com.yq.shop.utils.valid.group.UpdateGroup;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.validation.Valid;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.sql.Timestamp;

/**
 * 任务类
 * @author Administrator
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Task {
    /**
     * 任务id
     */
    @NotNull(message = "任务id不能为空",groups = {UpdateGroup.ValidateSequence.Validate1.class,
    UpdateGroup.infoValid1.Sequence.Validate1.class,})
    private Long taskId;
    /**
     * 任务名称
     */
    @NotEmpty(message = "任务名称不能为空", groups = {AddGroup.ValidateSequence.Validate1.class,})
    private String taskName;
    /**
     * 任务类型 1日常任务 2临时任务 3目标任务
     */
    @NotNull(message = "任务类型不能为空", groups = {AddGroup.ValidateSequence.Validate1.class,})
    @Min(value = 1, message = "任务类型非法参数", groups = {AddGroup.ValidateSequence.Validate2.class})
    @Max(value = 3, message = "任务类型非法参数", groups = {AddGroup.ValidateSequence.Validate2.class})
    private Integer title;
    /**
     * 任务详情
     */
    private String taskDescription;
    /**
     * 任务部门
     */
    @NotNull(message = "任务部门id不能为空", groups = {AddGroup.ValidateSequence.Validate1.class,})
    private Long departmentId;
    /**
     * 任务人员
     */
    @NotEmpty(message = "任务人员账号不能为空", groups = {AddGroup.ValidateSequence.Validate1.class,})
    private String userAccount;
    /**
     * 任务奖金
     */
    private String taskShare;
    /**
     * 任务提醒
     */
    @NotNull(message = "任务提醒时间不能为空",groups = UpdateGroup.infoValid1.Sequence.Validate1.class)
    private Timestamp taskRemind;
    /**
     * 任务创建时间
     */
    private Timestamp createTime;
    /**
     * 任务完成时间
     */
    private Timestamp finishTime;
    /**
     * 任务状态：0任务未开启 1任务进行中
     */
    private Integer taskState;
}
