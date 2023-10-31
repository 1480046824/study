package com.yq.luckdraw.utils.valid;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.cache.annotation.Cacheable;

import java.util.ArrayList;

/**
 * 身份证地区码校验mapper
 */
@Mapper
public interface AreaCodeMapper {

    @Select("select `area_code` from s_area_code")
    @Cacheable(value = "areaCode",key = "areaCode_All")
    public ArrayList<Long> selectAll();
}
