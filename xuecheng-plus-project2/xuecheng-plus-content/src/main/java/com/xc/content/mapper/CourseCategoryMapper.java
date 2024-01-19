package com.xc.content.mapper;

import com.xc.content.pojo.CourseCategory;
import com.xc.content.pojo.dto.CourseCategoryTreeDto;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CourseCategoryMapper {
    /**
     * 根据父类id查询课程分类信息
     * @param parentid 父类id
     * @return 返回对应课程分类信息
     */
    List<CourseCategoryTreeDto> selectTreeNodes(String parentid);
}
