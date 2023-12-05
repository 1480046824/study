package com.xc.base.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @Description: 分页请求参数对象
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PageParams {
    //当前页码默认值
    public static final long DEFAULT_PAGE_CURRENT = 1L;
    //每页记录数默认值
    public static final long DEFAULT_PAGE_SIZE = 10L;
    /**
     * 当前页码
     */
    private Long pageNo = DEFAULT_PAGE_CURRENT;

    /**
     * 每页记录数默认值
     */
    private Long pageSize = DEFAULT_PAGE_SIZE;
}
