package com.xc.content.pojo.dto;

import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @CLassName :   EditCourseDto
 * @description :
 * @Date :  2023/12/5 17:04
 * @Created BxSmecta
 */
@Data
public class EditCourseDto extends AddCourseDto{
//    @ApiModelProperty(value = "课程ID", required = true)
    @NotNull(message = "课程ID不能为空")
    private Long id;
}
