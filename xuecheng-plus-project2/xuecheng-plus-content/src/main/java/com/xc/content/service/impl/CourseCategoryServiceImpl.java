package com.xc.content.service.impl;

import com.xc.content.mapper.CourseCategoryMapper;
import com.xc.content.pojo.dto.CourseCategoryTreeDto;
import com.xc.content.service.CourseCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * @CLassName :   CourseCategoryServiceImpl
 * @description :
 * @Date :  2024/1/17 20:31
 * @Created BxSmecta
 */
@Service
public class CourseCategoryServiceImpl implements CourseCategoryService {
    @Autowired
    private CourseCategoryMapper mapper;

    @Override
    public List<CourseCategoryTreeDto> queryTreeNodes(String parentid) {
        //查询所有课程分类信息
        return queryTreeNodeByParenid(parentid);
    }

    /**
     * 根据父类id查询对应所有子类课程
     * @param parentid 父类id
     * @return 返回对应所有课程分类信息
     */
    private  List<CourseCategoryTreeDto> queryTreeNodeByParenid(String parentid){
        //根据父类id查询对应子类
        List<CourseCategoryTreeDto> courseCategoryTreeDtos = mapper.selectTreeNodes(parentid);
        //退出递归条件
        if(courseCategoryTreeDtos==null){
            return null;
        }
        //根据递归查询所有子类课程
        for (CourseCategoryTreeDto courseCategoryTreeDto : courseCategoryTreeDtos) {
            queryTreeNodeByParenid(courseCategoryTreeDto.getId());
            courseCategoryTreeDto.setChildrenTreeNodes(mapper.selectTreeNodes(courseCategoryTreeDto.getId()));
        }
        return courseCategoryTreeDtos;
    }
}
