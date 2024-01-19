package com.xc.content.service;

import com.xc.base.model.PageParams;
import com.xc.base.model.PageResult;
import com.xc.content.pojo.CourseBase;
import com.xc.content.pojo.dto.AddCourseDto;
import com.xc.content.pojo.dto.CourseBaseInfoDto;
import com.xc.content.pojo.dto.EditCourseDto;
import com.xc.content.pojo.dto.QueryCourseParamsDto;

public interface CourseBaseInfoService {
    /***
     * @description 课程查询
     * @param pageParams 分页参数
     * @param queryCourseParams 查询条件
     * @return com.xuecheng.base.model.PageResult<com.xuecheng.content.model.po.CourseBase>
     * @author jams
     * @date 2023/2/21 18:08
     */
    public PageResult<CourseBase> queryCourseBaseList(PageParams pageParams, QueryCourseParamsDto queryCourseParams);

    /***
     * @description 添加课程基本信息
     * @param companyId  教学机构id
     * @param addCourseDto  课程基本信息
     * @return com.xuecheng.content.model.dto.CourseBaseInfoDto
     * @author jams
     * @date 2023/2/22 15:20
     */
    CourseBaseInfoDto createCourseBase(Long companyId, AddCourseDto addCourseDto);
    /***
     * @description 根据ID查询课程基本信息
     * @param courseId 课程ID
     * @return java.util.List<com.xuecheng.content.model.dto.CourseCategoryTreeDto>
     * @author jams
     * @date 2023/2/22 17:29
     */
    public CourseBaseInfoDto getCourseBaseInfo(long courseId) ;

    /***
     * @description 修改课程信息
     * @param companyId 教学机构id
     * @param dto 课程基本信息
     * @return com.xuecheng.content.model.dto.CourseBaseInfoDto
     * @author jams
     * @date 2023/2/22 20:37
     */
    public CourseBaseInfoDto updateCourseBase(Long companyId, EditCourseDto dto);

    /***
     * @description 删除课程
     * @param companyId 公司ID
     * @param courseId 课程ID
     * @return void
     * @author jams
     * @date 2023/2/23 17:50
     */
    void delectCourse(Long companyId, Long courseId);
}
