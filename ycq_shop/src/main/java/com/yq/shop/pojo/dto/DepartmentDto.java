package com.yq.shop.pojo.dto;

import com.yq.shop.pojo.Department;
import com.yq.shop.utils.valid.group.AddGroup;
import com.yq.shop.utils.valid.group.SelectGroup;
import com.yq.shop.utils.valid.group.UpdateGroup;
import lombok.Data;

import javax.validation.constraints.NotEmpty;
import java.sql.Timestamp;

/**
 * 部门DTO类
 * 
 * @author Administrator
 *
 */
@Data
public class DepartmentDto extends Department {
	//用户部门信息
	/**
	 * 用户部门id
	 */
	private Long userDepartmentId;
	/**
	 * 用户账号
	 */
	@NotEmpty(message = "用户账号不能为空",groups = {AddGroup.ValidateSequence.Validate1.class,
			UpdateGroup.ValidateSequence.Validate1.class,
			SelectGroup.ValidateSequence.Validate1.class,
			SelectGroup.infoValid2.Sequence.Validate1.class,
	})
	private String userAccount;
	/**
	 * 用户父类(上司)账号
	 */
	@NotEmpty(message = "用户父类账号不能为空",groups = {SelectGroup.ValidateSequence.Validate1.class})
	private String userParentAccount;
	/**
	 * 部门职位
	 */
	@NotEmpty(message = "部门职位不能为空",groups = {AddGroup.ValidateSequence.Validate1.class})
	private String userPosition;
	/**
	 *部门经理
	 */
	private String departmentManagerAccount;
	/**
	 * 父类用户姓名
	 */
	private String userParentName;
	//任务信息

	public DepartmentDto() {
	}

	public DepartmentDto(Long departmentId, Long departmentFatherId, @NotEmpty(message = "部门名称不能为空", groups = {AddGroup.ValidateSequence.Validate1.class}) String departmentName, @NotEmpty(message = "部门职能不能为空", groups = {AddGroup.ValidateSequence.Validate1.class}) String departmentDescription, String departmentState, Timestamp createdDate, Long userDepartmentId, @NotEmpty(message = "用户账号不能为空", groups = {AddGroup.ValidateSequence.Validate1.class, UpdateGroup.ValidateSequence.Validate1.class, SelectGroup.class}) String userAccount, @NotEmpty(message = "用户父级id不能为空", groups = {SelectGroup.class}) String userParentAccount, @NotEmpty(message = "部门职位不能为空", groups = {AddGroup.ValidateSequence.Validate1.class}) String userPosition, String departmentManagerAccount, String userParentName) {
		super(departmentId, departmentFatherId, departmentName, departmentDescription, departmentState, createdDate);
		this.userDepartmentId = userDepartmentId;
		this.userAccount = userAccount;
		this.userParentAccount = userParentAccount;
		this.userPosition = userPosition;
		this.departmentManagerAccount = departmentManagerAccount;
		this.userParentName = userParentName;
	}

	public DepartmentDto(Long departmentId, Long departmentFatherId, String departmentName, String departmentDescription, String departmentState, Timestamp createdDate, Long userDepartmentId, String userAccount, String userParentAccount, String userPosition, String userParentName) {
		super(departmentId, departmentFatherId, departmentName, departmentDescription, departmentState, createdDate);
		this.userDepartmentId = userDepartmentId;
		this.userAccount = userAccount;
		this.userParentAccount = userParentAccount;
		this.userPosition = userPosition;
		this.userParentName = userParentName;
	}
}
