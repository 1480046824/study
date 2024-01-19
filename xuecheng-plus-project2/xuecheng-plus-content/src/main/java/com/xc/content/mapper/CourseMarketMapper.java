package com.xc.content.mapper;

import com.xc.content.pojo.CourseMarket;
import org.apache.ibatis.annotations.Mapper;

/**
 * @CLassName :   CourseMarketMapper
 * @description :
 * @Date :  2023/12/7 20:13
 * @Created BxSmecta
 */
@Mapper
public interface CourseMarketMapper {
    /**
     * 添加课程营销信息
     * @param courseMarket 课程营销对象
     * @return course_market表改变条数
     */
    int insertCourseMarket(CourseMarket courseMarket);

    /**
     * 改变课程营销信息
     * @param courseMarket 课程营销信息
     * @return course_market表改变条数
     */
    int updateCourseMarket(CourseMarket courseMarket);

    /**
     * 根据课程营销id查询课程营销计划
     * @param id 课程营销id
     * @return  CourseMarket对象
     */
    CourseMarket selectById(long id);

    /**
     * 根据课程营销id删除
     * @param id 课程营销id
     * @return course_market表改变条数
     */
    int delectById(long id);

    /**
     * 根据课程营销id查询数据条数
     * @param id 课程营销id
     * @return course_market表对应条数
     */
    long selectCountById(Long id);
}
