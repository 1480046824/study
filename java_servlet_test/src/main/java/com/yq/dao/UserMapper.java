package com.yq.dao;

import com.yq.pojo.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Select;

public interface UserMapper {
    @Select("select * from td_user where username=#{username}")
    User selectByUsername(User user);
    @Insert("insert into td_user(id,username,password) values(null,#{username},#{password})")
    void add(User user);
}
