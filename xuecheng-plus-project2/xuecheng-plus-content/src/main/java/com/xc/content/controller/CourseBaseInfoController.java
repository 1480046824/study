package com.xc.content.controller;

import com.xc.base.model.PageParams;
import com.xc.base.utils.Result;
import com.xc.content.pojo.dto.AddCourseDto;
import com.xc.content.pojo.dto.CourseBaseInfoDto;
import com.xc.content.pojo.dto.EditCourseDto;
import com.xc.content.pojo.dto.QueryCourseParamsDto;
import com.xc.content.service.CourseBaseInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.validation.constraints.NotNull;

@RestController
@RequestMapping("/course")
@Validated
public class CourseBaseInfoController {

    @Autowired
    private CourseBaseInfoService service;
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
        return Result.success(service.queryCourseBaseList(pageParams,queryCourseParams));
    }

    /**
     * 新增课程基础信息
     * @param addCourseDto
     * @return
     */
    @PostMapping("/create")
    public CourseBaseInfoDto createCourseBase(@RequestBody @Validated AddCourseDto addCourseDto){
        //机构id，由于认证系统没有上线暂时硬编码
        Long companyId = 22L;
        return service.createCourseBase(companyId,addCourseDto);
    }

    /**
     * 根据课程id查询课程基础信息
     * @param courseId
     * @return
     */
    @GetMapping("/get/{courseId}")
    public CourseBaseInfoDto getCourseBaseById(@PathVariable Long courseId){
        return service.getCourseBaseInfo(courseId);
    }

    /**
     * 修改课程基础信息
     * @param editCourseDto
     * @return
     */
    @PutMapping("/modify")
    public CourseBaseInfoDto modifyCourseBase(@Validated @RequestBody EditCourseDto editCourseDto){
        //机构id，由于认证系统没有上线暂时硬编码
        Long companyId = 1232141425L;
        return service.updateCourseBase(companyId,editCourseDto);
    }

    /**
     * 删除课程
     * @param courseId
     */
    @DeleteMapping("/remove/{courseId}")
    public void deleteCourse(@PathVariable @NotNull(message = "课程ID不能为空") Long courseId){
        //机构id，由于认证系统没有上线暂时硬编码
        Long companyId = 22L;
        service.delectCourse(companyId,courseId);
    }
}
