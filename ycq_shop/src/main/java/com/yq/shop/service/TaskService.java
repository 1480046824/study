package com.yq.shop.service;


import com.yq.shop.pojo.Task;

import java.util.List;
import java.util.concurrent.ExecutionException;

public interface TaskService {
	/**
	 * 添加任务
	 * @param tasks 任务类
	 * @return 返回true则添加成功，反之则添加失败
	 */
	boolean addTask(List<Task> tasks);

	/**
	 *  更新任务
	 * @param task 任务类
	 * @return 返回true则修改成功，反之则修改失败
	 */
	boolean updateTask(Task task);

	/**
	 *	查询任务
	 * @param task 任务类
	 * @return 返回任务集合
	 */
	List<Task> selectTask(Task task);

	/**
	 * 任务提醒
	 * @param task 任务类
	 * @return  返回true则设置成功，反之则设置失败
	 * @throws InterruptedException 中断异常
	 * @throws ExecutionException 执行异常
	 */
	boolean EventSetting(Task task)throws InterruptedException, ExecutionException;
}
