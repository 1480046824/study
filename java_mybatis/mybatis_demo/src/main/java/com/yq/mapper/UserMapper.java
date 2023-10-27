package com.yq.mapper;

import com.yq.mybatis.User;
import org.apache.ibatis.annotations.*;

import java.util.List;
import java.util.Map;

public interface UserMapper {
    List<User> selectAll();
    /**
     * 注解查询
     */
   @Select("select * from td_user where id=#{id}")
   User selectup(Integer id);
    /**
     * 增
     */
    @Insert("insert into td_user(username,password,gender,addr) values(#{username},#{password},#{gender},#{addr})")
    void insertTest(Map map);
    /**
     * 删
     */
    @Delete("delete from td_user where id=#{id}")
    void deleteTest(Integer id);
    /**
     * 批量删除
     */
    void deletesTest(@Param("ids")int[] ids);
    /**
     * 改
     */
    @Update("update td_user set password=#{password} where id=#{id}")
    void updateTest(Map map);
}
