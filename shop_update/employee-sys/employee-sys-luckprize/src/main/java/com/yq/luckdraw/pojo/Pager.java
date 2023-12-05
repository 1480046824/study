package com.yq.luckdraw.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * 分页类
 * @param <T>
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pager<T>  implements Serializable {
    private static final long serialVersionUID = -2722974856386365295L;
    private Integer page;//分页起始页
    private Integer size;//每页记录数
    private List<T> data;//返回的记录集合
    private long total;//总记录条数
}

