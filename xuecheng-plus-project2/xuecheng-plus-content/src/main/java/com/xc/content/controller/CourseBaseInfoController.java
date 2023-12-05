package com.xc.content.controller;

import com.xc.base.model.PageParams;
import com.xc.base.utils.Result;
import com.xc.content.pojo.dto.QueryCourseParamsDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/course")
public class CourseBaseInfoController {

    /**
     * <p>
     * 不输入查询条件时输入全部课程信息;
     * 输入查询条件查询符合条件的课程信息;
     * </p>
     *
     * 课程查询
     * @param pageParams 分页请求参数
     * @param queryCourseParams 课程查询参数
     * @return 课程基础信息对象集合
     */
    @GetMapping("/list")
    public Result selectList(PageParams pageParams,QueryCourseParamsDto queryCourseParams){
        return Result.success(null);
    }
}
