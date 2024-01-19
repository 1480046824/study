package com.xc.content.mapper;

import com.xc.base.model.PageParams;
import com.xc.content.pojo.CourseBase;
import com.xc.content.pojo.dto.QueryCourseParamsDto;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CourseBaseInfoMapper {
    /**
     * 不输入查询条件时输入全部课程信息并分页展示;
     * 输入查询条件查询符合条件的课程信息并分页展示;
     * @param pageParams 分页参数
     * @param queryCourseParams 查询请求参数
     * @return 返回课程基本信息集合
     */
    List<CourseBase> selectList(@Param("pageParams") PageParams pageParams,@Param("qcp") QueryCourseParamsDto queryCourseParams);

    /**
     * <p>不输入查询条件时查询course_base表所有条数;
     *    输入查询条件查询符合条件的course_base表条数
     * @param queryCourseParams 查询请求参数
     * @return  course_base表条数
     */
    long selectCount(@Param("qcp")QueryCourseParamsDto queryCourseParams);

    /**
     * 添加课程基础信息
     * @param courseBase 课程基础信息对象
     * @return course_base表改变条数
     */
    int insertCourse(CourseBase courseBase);

    /**
     * 查询课程基础信息根据课程id
     * @param courseId 课程id
     * @return CourseBase对象
     */
    CourseBase selectById(long courseId);

    /**
     * 根据课程id修改
     * @param courseBase 课程基础信息
     * @return course_base表改变条数
     */
    int updateById(CourseBase courseBase);

    /**
     * 根据课程id删除
     * @param id 课程id
     * @return course_base表改变条数
     */
    int deleteById(long id);
}
