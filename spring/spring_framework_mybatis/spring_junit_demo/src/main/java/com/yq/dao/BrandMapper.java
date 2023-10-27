package com.yq.dao;

import com.yq.pojo.Brand;
import org.apache.ibatis.annotations.Select;

public interface BrandMapper {
    @Select("Select * from td_brand where name=#{name}")
    Brand selectByName(String name);
}
