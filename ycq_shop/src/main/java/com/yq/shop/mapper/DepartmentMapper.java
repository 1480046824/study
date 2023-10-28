package com.yq.shop.mapper;

import com.yq.shop.pojo.Department;
import com.yq.shop.pojo.dto.DepartmentDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;

import java.util.List;


@Mapper
public interface DepartmentMapper {
	/**
	 * 添加部门
	 */
	@CacheEvict(value = "department",allEntries = true)
	int add(Department department);
	/**
	 * 删除部门
	 */
	@CacheEvict(value = "department",allEntries = true)
	int deleteByDepartmentId(Department department);
	/**
	 * 根据部门id查询同级的部门基本信息
	 */
	@Cacheable(value = "department",key = "department_id_+#department.departmentId")
	List<DepartmentDto> selectBaseInfo(@Param("departmentFatherId") Long departmentFatherId, @Param("list") List<Long> departmentIds);
	/**
	 * 根据父级id查询
	 */
	@Cacheable(value = "department",key = "department_fid_+#department.departmentId")
	List<Department> selectByDepartmentFatherId(Department department);

	/**
	 * 根据部门id查询部门条数
	 * @param department 部门类
	 * @return 根据id查询的部门数据条数
	 */
	@Cacheable(value = "department",key = "department_id_count_+#department.departmentId")
	int selectCountByDepartmentId(Department department);
}
