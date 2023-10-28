package com.yq.shop.mapper;

import com.yq.shop.pojo.UserEducation;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserEducationMapper {
    /**
     * 保存学历信息
     * @return
     */
    public Integer save(UserEducation userEducation);

    /**
     * 根据userId更改学历信息
     * @return
     */
    public Integer updateByUserId(UserEducation userEducation);

}
