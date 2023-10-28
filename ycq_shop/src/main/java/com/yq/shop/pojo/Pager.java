package com.yq.shop.pojo;

import lombok.Data;

import java.util.List;

/**
 * 分页类
 * @param <T>
 */
@Data
public class Pager<T> {
    private Integer page;//分页起始页
    private Integer size;//每页记录数
    private List<T> data;//返回的记录集合
    private long total;//总记录条数
}

