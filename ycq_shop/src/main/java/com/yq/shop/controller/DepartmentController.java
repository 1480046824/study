package com.yq.shop.controller;

import com.yq.shop.common.RequirePermission;
import com.yq.shop.pojo.Department;
import com.yq.shop.pojo.Logs;
import com.yq.shop.pojo.UserDepartment;
import com.yq.shop.pojo.dto.DepartmentDto;
import com.yq.shop.pojo.dto.UserDto;
import com.yq.shop.service.DepartmentService;
import com.yq.shop.service.UserAuthService;
import com.yq.shop.utils.Result;
import com.yq.shop.utils.logs.LogsLevel;
import com.yq.shop.utils.logs.LogsRecord;
import com.yq.shop.utils.valid.group.AddGroup;
import com.yq.shop.utils.valid.group.DeleteGroup;
import com.yq.shop.utils.valid.group.SelectGroup;
import com.yq.shop.utils.valid.group.UpdateGroup;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;



@RestController
@RequestMapping("/department")
public class DepartmentController {
	// 日志对象
	private final static Logger logger = LoggerFactory.getLogger(DepartmentController.class);

	@Autowired
	private DepartmentService departmentService;
	@Autowired
	private LogsRecord logsRecord;

	/**
	 * 添加部门
	 */
	@PostMapping("/add")
	@RequirePermission(18L)
	public Result<String> addDepartment(@Validated(AddGroup.class) @RequestBody DepartmentDto departmentDto) {
		// 添加部门
		boolean result = departmentService.add(departmentDto);
		if (!result) {
			return Result.fail("部门添加失败");
		}
		return Result.success("部门添加成功");
	}

	/**
	 * 删除部门
	 */
	@DeleteMapping("/remove")
	@RequirePermission(19L)
	public Result<String> deleteDepartment(@Validated(DeleteGroup.class) @RequestBody DepartmentDto department) {

		boolean result = departmentService.delete(department);
		if (!result) {
			return Result.fail("部门删除失败");
		}
		return Result.success("部门删除成功");
	}

	/**
	 * 查询部门:查询同级，同上司的部门基本信息
	 */
	@GetMapping("/select/info")
	@RequirePermission(16L)
	public Result<DepartmentDto> selectBaseInfo(@Validated(SelectGroup.class) @RequestBody DepartmentDto department) {
		// 查询部门
		List<DepartmentDto> result = departmentService.selectBaseInfo(department);
		if (result == null) {
			return Result.fail("");
		}
		return Result.success(result);
	}

	/**
	 * 查询子部门基本信息
	 */
	@GetMapping("/select/son/department")
	@RequirePermission(16L)
	public Result<Department> selectSonDepartInfo(@Validated(SelectGroup.infoValid1.class) @RequestBody DepartmentDto department) {
		// 查询部门
		List<Department> sonDepartments = departmentService.selectSDP(department);
		if (sonDepartments.isEmpty()) {
			return Result.fail(null);
		}
		return Result.success(sonDepartments);
	}

	/**
	 * 查询子部门人员基本信息
	 */
	@GetMapping("/select/son/people")
	@RequirePermission(16L)
	public Result<DepartmentDto> selectSonPeopleInfo(@Validated(SelectGroup.infoValid2.class) @RequestBody DepartmentDto department) {
		// 查询部门
		List<UserDto> sonDepartmentPeoples = departmentService.selectSSPI(department);
		if (sonDepartmentPeoples == null || sonDepartmentPeoples.size() == 0) {
			return Result.fail("查询失败");
		}
		return Result.success(sonDepartmentPeoples);
	}

	/**
	 * 部门人员的更新
	 */
	@PutMapping("/update/people/{account}")
	@RequirePermission(17L)
	public Result<String> updateUserDepartment(@PathVariable("account") String account,@Validated(UpdateGroup.class) @RequestBody UserDepartment userDepartment) {
		// 部门人员的更新
		boolean result = departmentService.updateUserDepartment(userDepartment);
		if (!result) {
			return Result.fail("部员更新成功");
		}
		return Result.success("部员更新失败");
	}

	/**
	 * 部门人员查询
	 */
	@GetMapping("/select/people/{account}")
	@RequirePermission(16L)
	public Result<UserDepartment> selectUserDepartment(@PathVariable("account") String account,@Validated(SelectGroup.class) @RequestBody UserDepartment userDepartment) {
		// 部门人员的查询
		UserDepartment ud = departmentService.selectUserDepartment(userDepartment);
		if (ud == null) {
			return Result.fail("查询失败");
		}
		return Result.success(ud);
	}

	/**
	 * 部门职位查询
	 */
	@GetMapping("/select/position/{account}")
	@RequirePermission(16L)
	public Result<UserDepartment> selectUserPosition(@PathVariable("account") String account,@Validated(SelectGroup.infoValid1.class) @RequestBody UserDepartment userDepartment) {
		UserDepartment ud = departmentService.selectUserDepartment(userDepartment);
		if (ud == null) {
			return Result.fail("查询失败");
		}
		return Result.success(ud);
	}

	/**
	 * 部门职位更新
	 */
	@PutMapping("/update/position/{account}")
	@RequirePermission(17L)
	public Result<String> updateUserPosition( @PathVariable("account") String account, @Validated(UpdateGroup.infoValid1 .class) @RequestBody UserDepartment userDepartment) {
		boolean result = departmentService.updateUserDepartment(userDepartment);
		if (!result) {
			return Result.fail("部员更新成功");
		}
		return Result.success("部员更新失败");
	}

	/**
	 * 添加部员
	 * @param userDepartment
	 * @return
	 */
	@PutMapping("/add/userDepartment")
	public Result<String> addUserDepartment(@Validated(AddGroup.class) @RequestBody UserDepartment userDepartment){
		boolean result = departmentService.addUserDepartment(userDepartment);
		if(!result){
			return Result.fail("添加部员失败");
		}
		return Result.success("添加部员成功");
	}
	
} 
