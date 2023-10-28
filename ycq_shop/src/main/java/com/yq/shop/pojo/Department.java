package com.yq.shop.pojo;

import com.yq.shop.utils.valid.group.AddGroup;
import com.yq.shop.utils.valid.group.DeleteGroup;
import com.yq.shop.utils.valid.group.SelectGroup;
import lombok.Data;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import java.sql.Timestamp;

/**
 * 部门类
 * @author Administrator
 *
 */
@Data
public class Department {
	/**
	 * 部门id
	 */
	@NotNull(message = "部门id不能为空",groups = {DeleteGroup.ValidateSequence.Validate1.class,
			SelectGroup.infoValid1.Sequence.Validate1.class,
			SelectGroup.infoValid2.Sequence.Validate1.class
	})
	private Long departmentId;
	/**
	 * 部门父级id
	 */
	private Long departmentFatherId;
	/**
	 * 部门名称
	 */
	@NotEmpty(message = "部门名称不能为空",groups = {AddGroup.ValidateSequence.Validate1.class})
	private String departmentName;
	/**
	 * 部门职能
	 */
	@NotEmpty(message = "部门职能不能为空",groups = {AddGroup.ValidateSequence.Validate1.class})
	private String departmentDescription;
	/**
	 * 部门级别：1部门一级，2部门二级，3部门三级
	 */
	@NotEmpty(message = "部门级别不能为空",groups = {SelectGroup.ValidateSequence.Validate1.class})
	@Min(value = 1,message = "部门级别为非法数据",groups = {SelectGroup.ValidateSequence.Validate1.class})
	@Max(value = 3,message = "部门级别为非法数据",groups = {SelectGroup.ValidateSequence.Validate1.class})
	private  String departmentLevel;
	/**
	 *部门状态
	 */
	private String departmentState;
	/**
	 * 创建日期
	 */
	private Timestamp createdDate;

	public Department() {
	}

	public Department(Long departmentId){
		this.departmentId = departmentId;
	}

	public Department(Long departmentId, Long departmentFatherId, @NotEmpty(message = "部门名称不能为空", groups = {AddGroup.ValidateSequence.Validate1.class}) String departmentName, @NotEmpty(message = "部门职能不能为空", groups = {AddGroup.ValidateSequence.Validate1.class}) String departmentDescription, String departmentState, Timestamp createdDate) {
		this.departmentId = departmentId;
		this.departmentFatherId = departmentFatherId;
		this.departmentName = departmentName;
		this.departmentDescription = departmentDescription;
		this.departmentState = departmentState;
		this.createdDate = createdDate;
	}
}
