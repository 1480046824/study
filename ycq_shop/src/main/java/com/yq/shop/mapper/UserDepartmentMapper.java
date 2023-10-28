package com.yq.shop.mapper;

import com.yq.shop.pojo.UserDepartment;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;

import java.util.List;



@Mapper
public interface UserDepartmentMapper {
	/**
	 *添加部员
	 */
	@CacheEvict(value = "userDepartment",allEntries = true)
	int add(UserDepartment userDepartment);

	/**
	 * 根据部门id删除部员
	 */
	@CacheEvict(value = "userDepartment",key = "userDepartment_id_+#deparetmntId")
	int deleteByDepartmentId(Long deparetmntId);
	/**
	 * 查询同上司的部门id
	 */
	@Cacheable(value = "userDepartment",key = "userDepartment_upa_+#userParentAccount")
	List<Long> selectIsUPA(String userParentAccount);
	/**
	 * 根据部门id查找
	 */
	@Cacheable(value = "userDepartment",key = "userDepartment_id_+#departmentId")
	List<UserDepartment> selectByDepartmentId(@Param("departmentId") Long departmentId);
	/**
	 * 更新部员
	 */
	@CacheEvict(value = "userDepartment",allEntries = true)
	int updateByAccount(UserDepartment userDepartment);
	/**
	 * 根据用户账号查询
	 */
	@Cacheable(value = "userDepartment",key = "userDepartment_ua_+#userDepartment.userAccount")
	UserDepartment selectByUserAccount(UserDepartment userDepartment);

}
