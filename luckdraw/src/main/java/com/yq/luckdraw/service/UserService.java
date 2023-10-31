package com.yq.luckdraw.service;

import com.yq.luckdraw.pojo.User;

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
    boolean login(User user);
}
