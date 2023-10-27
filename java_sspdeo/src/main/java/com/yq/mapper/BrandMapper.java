package com.yq.mapper;

import com.yq.pojo.Brand;
import com.yq.pojo.User;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface BrandMapper {
    /**
     * 查询所有
     * @return
     */
        @Select("select * from td_brand")
        @ResultMap("resultMap")
        List<Brand> selectAll();

    /**
     * 添加
     * @param brand
     */
    @Insert("insert into td_brand values(null,#{brandName},#{ordered},#{description},#{status})")
        void add(Brand brand);
    /**
     * 回显
     */
    @Select("select * from td_brand where id=#{id}")
    @ResultMap("resultMap")
    Brand selectById(Integer id);

    /**
     * 修改
     * @param brand
     */
    @Update("update td_brand set brand_name=#{brandName},ordered=#{ordered},description=#{description},status=#{status} where id=#{id}")
    void modify(Brand brand);

    /**
     * 删除
     * @param id
     */
    @Delete("delete from td_brand where id=#{id}")
    void delete(Integer id);

    }



