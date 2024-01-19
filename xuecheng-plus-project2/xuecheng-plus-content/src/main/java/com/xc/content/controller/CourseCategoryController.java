package com.xc.content.controller;

import com.xc.content.pojo.dto.CourseCategoryTreeDto;
import com.xc.content.service.CourseCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.NotBlank;
import java.util.List;

/**
 * @CLassName :   CourseCategoryController
 * @description : 课程分类Controller层
 * @Date :  2024/1/17 18:22
 * @Created BxSmecta
 */
@RestController
@RequestMapping("/course-category")
@Validated
public class CourseCategoryController {
    @Autowired
    private CourseCategoryService service;

    /**
     * 查询所有课程分类信息
     * @param parentid 该课程计划顶级父类id
     * @return
     */
    @GetMapping("/tree-nodes")
    public List<CourseCategoryTreeDto> queryTreeNodes(@NotBlank(message = "课程计划父类id不能为空") String parentid){
        return service.queryTreeNodes(parentid);
    }
}
