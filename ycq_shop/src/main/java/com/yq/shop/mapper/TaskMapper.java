package com.yq.shop.mapper;

import com.yq.shop.pojo.Task;
import org.apache.ibatis.annotations.Mapper;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;

import java.util.List;

@Mapper
public interface TaskMapper {
	/**
	 * 添加任务
	 * @return
	 */
	@CacheEvict(value = "task",allEntries = true)
	int add(Task task);
	/**
	 * 更新任务
	 */
	@CacheEvict(value = "task",allEntries = true)
	int updateById(Task task);
	/**
	 * 根据任务人员查询任务
	 */
	@Cacheable(value = "task",key = "task_+#task.userAccount")
	Task selectByUser(Task task);
	/**
	 * 根据部门id查询任务
	 */
	@Cacheable(value = "task",key = "task_+#task.userAccount+#task.departmentId")
	List<Task> selectByDepartment(Task task);
	/**
	 * 查询所有任务
	 */
	@Cacheable(value = "task",key = "task_all")
	List<Task> selectAll(Task task);

}
