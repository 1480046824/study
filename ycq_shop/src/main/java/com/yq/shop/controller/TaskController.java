package com.yq.shop.controller;

import java.util.List;
import java.util.concurrent.ExecutionException;

import com.yq.shop.pojo.Task;
import com.yq.shop.service.TaskService;
import com.yq.shop.utils.Result;
import com.yq.shop.utils.valid.ValidList;
import com.yq.shop.utils.valid.group.AddGroup;
import com.yq.shop.utils.valid.group.UpdateGroup;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/task")
public class TaskController {
	@Autowired
	private TaskService taskService;
	
	/**
	 * 添加任务1：任务名，任务详情
	 * 添加任务2：任务名，任务详情、任务部门：Task类userAccount属性为0表示添加部门任务
	 * 添加任务3：任务名，任务详情、任务人员
	 *  添加任务4：任务名，任务详情、任务部门、任务人员
	 */
	@PostMapping("/add/{account}")
	public Result<String> addTask(@PathVariable String account,@Validated(AddGroup.class) @RequestBody ValidList<Task> task){
		boolean result = taskService.addTask(task);
		if(!result) {
			return Result.fail("任务添加失败");
		}
		return Result.success("任务添加成功");
	}

	/**
	 * 任务更新
	 * @param account 用户账号
	 * @param task 任务类
	 * @return 返回 通用返回结果类
	 */
	@PutMapping("/update/{account}")
	public Result<String> updateTask(@PathVariable String account,@Validated(UpdateGroup.class)@RequestBody Task task){
		boolean result = taskService.updateTask(task);
		if(!result) {
			return Result.fail("任务更新失败");
		}
		return Result.success("任务更新成功");
	}

	/**
	 * 任务查询
	 * @param account 用户账号
	 * @param task 任务类
	 * @return 返回 通用返回结果类
	 */
	@GetMapping("/select/{account}")
	public Result<Task> selectTask(@PathVariable String account, @RequestBody Task task){
		//数据校验
		if(task == null ){
			return Result.fail("任务不能为空");
		}
		List<Task> result = taskService.selectTask(task);
		if(result == null) {
			return Result.fail(result);
		}
		return Result.success(result);
	}
	/**
	 * 任务提醒
	 * @throws ExecutionException 
	 * @throws InterruptedException 
	 */
	@PutMapping("/remind/{account}")
	public Result<String> updateEventSetting(@PathVariable("account") String account,@Validated(UpdateGroup.infoValid1.class) @RequestBody Task task) throws InterruptedException, ExecutionException{
		boolean result = taskService.EventSetting(task);
		if(!result) {
			return Result.fail("事件设置失败");
		}
		return Result.success("事件设置成功");
	}

}
