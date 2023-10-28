package com.yq.shop.service;

import com.yq.shop.pojo.Department;
import com.yq.shop.pojo.UserDepartment;
import com.yq.shop.pojo.dto.DepartmentDto;
import com.yq.shop.pojo.dto.UserDto;

import java.util.List;

public interface DepartmentService {
	/**
	 * 添加部门
	 */
	boolean add(DepartmentDto departmentDto);
	/**
	 * 删除部门
	 */
	boolean delete(Department department);
	/**
	 * 查询部门:查询同级，同上司的部门基本信息
	 */
	List<DepartmentDto> selectBaseInfo(DepartmentDto department);
	/**
	 * 查询子部门信息
	 */
	List<Department> selectSDP(DepartmentDto department);
	/**
	 *  查询子部门人员基本信息
	 */
	List<UserDto> selectSSPI(DepartmentDto department);
	/**
	 * 更新部员
	 */
	boolean updateUserDepartment(UserDepartment userDepartment);
	/**
	 * 查询部员
	 */
	UserDepartment selectUserDepartment(UserDepartment userDepartment);

	/**
	 * 添加部员
	 * @param userDepartment 用户部门实体类
	 * @return 返回true则表示添加成功，false则表示添加失败
	 */
	boolean addUserDepartment(UserDepartment userDepartment);
}
