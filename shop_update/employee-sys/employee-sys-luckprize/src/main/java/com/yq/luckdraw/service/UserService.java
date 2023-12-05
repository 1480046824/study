package com.yq.luckdraw.service;

import com.yq.luckdraw.pojo.Pager;
import com.yq.luckdraw.pojo.Prize;
import com.yq.luckdraw.pojo.User;
import org.apache.ibatis.annotations.Param;

import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * @Classname UserService
 * @Description 用户业务类
 * @Date 2023/10/31 10:59
 * @Created by Administrator
 */
public interface UserService {
    /**
     * 用户登录接口
     * @param user 用户类
     * @return 返回true则登录成功，返回false则登录失败
     */
    boolean login(User user, HttpServletRequest request);

    /**
     * 用户更新
     * @param user 用户对象
     * @return 返回true则用户更新成功，返回false则用户更新失败
     */
    boolean updateByUserAccount(User user);

    /**
     * 用户抽奖
     * @param user 用户对象
     * @return 返回奖品对象
     */
    Prize luckDraw(User user);

    /**
     * 根据用户账号查询对应所有奖品
     *
     * @return 返回用户对象
     */
    User selectByUserAccount(String userAccount);


    /**
     * 分页展示人员
     *
     * @param page 当前页码数
     * @param size 当前每页条数
     * @return 返回分页对象
     */
    Pager selectPager(Integer page, Integer size);

    /**
     * 根据用户姓名和人员类别模糊查询
     * @param userName 用户姓名
     * @param userCategory 用户类别
     * @return 返回用户对象集合
     */
    List<User> selectLikeMatching(@Param("userName")String userName,@Param("userCategory") String userCategory);

    /**
     * 批量删除用户
     *
     * @param ids 用户id
     * @return true则删除成功，返回false删除失败
     */
    boolean deleteByIds(long[] ids);


}
