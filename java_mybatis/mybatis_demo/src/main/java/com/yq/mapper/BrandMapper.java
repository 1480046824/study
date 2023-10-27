package com.yq.mapper;


import com.yq.mybatis.Brand;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 *查询所有
 */
public interface BrandMapper {
    List<Brand> selectAll();
    Brand selectId(int id);
    List<Brand> selectByCondition(Brand brand);
    /**
     * 添加
     */
    int add(Map map);
    /**
     * 修改
     */
    void update(Map map);
    /**
     * 删除
     */
    void delete(Integer id);
    /**
     * 批量删除
     */
    void deletes(@Param("ids")Integer[] ids);
}