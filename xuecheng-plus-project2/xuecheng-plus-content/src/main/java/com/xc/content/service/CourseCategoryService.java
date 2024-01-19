package com.xc.content.service;

import com.xc.content.pojo.dto.CourseCategoryTreeDto;

import java.util.List;

public interface CourseCategoryService {
    /**
     * 查询所有课程分类信息
     * @param parentid 该课程计划顶级父类id
     * @return
     */
    List<CourseCategoryTreeDto> queryTreeNodes(String parentid);
}
