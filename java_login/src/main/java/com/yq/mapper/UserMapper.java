package com.yq.mapper;

import com.yq.pojo.User;
import org.apache.ibatis.annotations.Param;

public interface UserMapper {
    User select(@Param("username")String username,@Param("password")Integer password);
    int insert(@Param("username")String username,@Param("password")Integer password);
}
