package com.yq.shop.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import com.yq.shop.mapper.TaskMapper;
import com.yq.shop.mapper.UserDepartmentMapper;
import com.yq.shop.pojo.Task;
import com.yq.shop.pojo.UserDepartment;
import com.yq.shop.service.TaskService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@Slf4j
//开启事务
@Transactional
public class TaskServiceImpl implements TaskService {
    @Autowired
    private TaskMapper taskMapper;
    @Autowired
    private UserDepartmentMapper userDepartmentMapper;

    /**
     * 添加任务
     *
     * @param tasks 任务类
     * @return 返回true则添加成功，反之则添加失败
     */
    @Override
    public boolean addTask(List<Task> tasks) {
        int i = 1;
        for (Task task : tasks) {
            // 获取该部门所有部员
            List<UserDepartment> uds = userDepartmentMapper.selectByDepartmentId(task.getDepartmentId());
            if (uds == null || uds.size() <= 0) {
                log.debug("该部门没有成立");
                break;
            }
            //过滤不属于该部门的成员
            List<UserDepartment> ud = uds.stream().filter(ud1 -> ud1.getUserAccount().equals(task.getUserAccount()))
                    .collect(Collectors.toList());
            if (ud.size() <= 0 || ud == null) {
                log.debug("该部员不属于该部门");
                break;
            }

            // 添加任务
            if (taskMapper.add(task) > 0) {
                i += 1;
            }
            ;
        }
        if (tasks.size() != i) {
            log.debug("添加任务失败");
            return false;
        }
        log.debug("任务添加成功");
        return true;
    }

    /**
     * 更新任务
     *
     * @param task 任务类
     * @return 返回true则修改成功，反之则修改失败
     */
    @Override
    public boolean updateTask(Task task) {
        // 更新任务
        if (taskMapper.updateById(task) <= 0) {
            log.debug("任务更新失败");
            return false;
        }
        log.debug("任务更新成功");
        return true;
    }

    /**
     * 查询任务
     *
     * @param task 任务类
     * @return 返回任务集合
     */
    @Override
    public List<Task> selectTask(Task task) {
        List<Task> tasks = new ArrayList<>();
        // 根据任务人员查询任务
        if (task.getUserAccount() != null) {
            tasks.add(taskMapper.selectByUser(task));
        } else if (task.getDepartmentId() != null && task.getUserAccount() == "0") {
            // 查询部门的任务
            tasks = taskMapper.selectByDepartment(task);
        } else if (task.getDepartmentId() != null) {
            // 查询部门和部门人员的任务
            tasks = taskMapper.selectByDepartment(task);
        } else {
            // 查询所有任务
            tasks = taskMapper.selectAll(task);
        }
        return tasks;
    }

    /**
     * 事件提醒
     *
     * @throws ExecutionException
     * @throws InterruptedException
     */
    @Override
    public boolean EventSetting(Task task) throws InterruptedException, ExecutionException {
        // 获取当前时间和目标时间的时间差（毫秒）
        Long targetTime = task.getTaskRemind().getTime() - System.currentTimeMillis();
        targetTime = Math.max(targetTime, 0);
        // 设置定时任务
        ScheduledFuture<Boolean> scheduleFuture = Executors.newScheduledThreadPool(9).schedule(new Callable() {
            @Override
            public Object call() throws Exception {
                try {// 在这里编写定时执行的任务逻辑
                    System.out.println("触发定时任务：" + task.getTaskId());
                    // 可以实现具体的提醒功能，如发送提醒通知等
                    // 发送短信
                    /* SMSUtils.sendMessage("","",user.getPhone(),code); */
                    return true;
                } catch (Exception e) {
                    return false;
                }
            }

        }, targetTime, TimeUnit.MILLISECONDS);
        // 判断定时任务是否执行成功
        if (!scheduleFuture.get()) {
            log.debug("事件设置异常");
            return false;
        }
        // 将事件发生时间存入数据库
        if (taskMapper.updateById(task) <= 0) {
            log.debug("设置事件提醒失败");
            return false;
        }
        log.debug("设置事件提醒成功");
        return true;

    }
}
