package com.xc.content.pojo.dto;

import com.xc.content.pojo.CourseCategory;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @CLassName :   CourseCategoryTreeDto
 * @description : 课程分类树Dto
 * @Date :  2024/1/17 19:52
 * @Created BxSmecta
 */
@Data
public class CourseCategoryTreeDto extends CourseCategory implements Serializable {
    List childrenTreeNodes;
}
