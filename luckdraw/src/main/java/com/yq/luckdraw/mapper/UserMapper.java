package com.yq.luckdraw.mapper;

import com.yq.luckdraw.pojo.User;
import org.apache.ibatis.annotations.Mapper;

/**
 * @Classname UserMapper
 * @Description
 * @Date 2023/10/31 11:11
 * @Created by Administrator
 */
@Mapper
public interface UserMapper {

    /**
     *根据账号查找
     * @param user 用户对象
     * @return 返回user对象
     */
    User selectByAccount(User user);

    /**
     * 添加用户
     * @param user 用户对象
     * @return 返回p_user表条数改变
     */
    int addUser(User user);

    /**
     * 根据用户账号更新
     * @param user 用户对象
     * @return 返回p_user表条数改变
     */
    int updateByUserAccount(User user);
}
