package com.yq.luckdraw.mapper;

import com.yq.luckdraw.pojo.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;
import java.util.Map;

/**
 * @Classname UserMapper
 * @Description
 * @Date 2023/10/31 11:11
 * @Created by Administrator
 */
@Mapper
public interface UserMapper {

    /**
     * 根据账号查找
     *
     * @param user 用户对象
     * @return 返回user对象
     */
    User selectByAccount(User user);

    /**
     * 添加用户
     *
     * @param user 用户对象
     * @return 返回p_user表条数改变
     */
    int addUser(User user);

    /**
     * 根据用户账号更新
     *
     * @param user 用户对象
     * @return 返回p_user表条数改变
     */
    int updateByUserAccount(User user);

    /**
     * 分页查询
     *
     * @return 返回user对象集合
     */
    List<User> selectPager(Map<String, Object> params);

    /**
     * 查询p_user表总条数
     *
     * @return 返回p_user表总条数
     */
    long selectAllCount();

    /**
     * 根据用户姓名和人员类别模糊查询
     * @param userName 用户姓名
     * @param userCategory 用户类别
     * @return 返回用户对象集合
     */
    List<User> selectLikeMatching(String userName, String userCategory);


    /**
     * 批量删除用户
     *
     * @param ids 用户id
     * @return 返回p_user表条数改变
     */
    int deleteByIds(@Param("ids") long[] ids);

    /**
     * 根据用户id查询
     * @param id 用户id
     * @return 返回用户对象
     */
    User selectById(long userId);
}
