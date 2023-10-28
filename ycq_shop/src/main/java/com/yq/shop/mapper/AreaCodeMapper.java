package com.yq.shop.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.cache.annotation.Cacheable;

import java.util.ArrayList;

@Mapper
public interface AreaCodeMapper {

    @Select("select `area_code` from s_area_code")
    @Cacheable(value = "areaCode",key = "areaCode_All")
    public ArrayList<Long> selectAll();
}
