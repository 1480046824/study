package com.yq.mapper;

import com.yq.pojo.Brand;
import com.yq.pojo.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

public interface UserMapper {
    /**
     * 登录
     */
    @Select("select * from td_user where username=#{username} and password=#{password}" )
    User login(@Param("username")String username, @Param("password")Integer password);
    /**
     * 注册
     */
    @Select("select * from td_user where username=#{username}")
    User selectById(User user);
    @Insert("insert into td_user values(null,#{username},#{password})")
    void add(User user);
}
