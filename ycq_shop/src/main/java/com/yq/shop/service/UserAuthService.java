package com.yq.shop.service;

import com.yq.shop.pojo.User;
import com.yq.shop.pojo.UserAuth;

import java.util.List;

public interface UserAuthService {
    /**
     * 特殊赋予员工权限
     */

    public String giveAuth(UserAuth userAuth, List<UserAuth> giveUserAuths);
    /**
     * 赋予员工对应身份权限
     */
    public String giveBaseAuth(User user);
    /**
     * 权限校验
     */
    String checkAuth(List<UserAuth> checkAuths);
    /**
     * 删除权限
     */
    boolean deleteAuth(User user,long[] authIds);
}
