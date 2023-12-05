package com.xc.base.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * @Description： 分页返回结果对象
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageResult<T> {
    private Long page;//分页起始页
    private Long size;//每页记录数
    private List<T> items;//数据列表
    private Long total;//总记录条数
}
