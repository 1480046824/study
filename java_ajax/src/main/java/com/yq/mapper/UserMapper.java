package com.yq.mapper;

import com.yq.pojo.User;
import org.apache.ibatis.annotations.Select;

public interface UserMapper {
    /**
     * 查询用户名
     */
    @Select("select * from td_user where username=#{username}")
    User selectByName(String username);
}
