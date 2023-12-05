package com.yq.luckdraw.service;

import com.yq.luckdraw.pojo.Auth;
import com.yq.luckdraw.pojo.UserAuth;

import java.util.List;

public interface UserAuthService {

    /**
     * 根据用户账号查询用户对应权限
     * @param userAccount 用户账号
     * @return 返回用户权限dto对象
     */
    List<Auth> selectAuthByUserAccount(String userAccount);

    /**
     * 修改用户对应权限
     * @param userAccount 用户账号
     * @param ids 权限id数组
     * @param currentUserAccount 当前登录账号
     * @return true修改成功，false修改失败
     */
    boolean updateAuthByUserAccount(String userAccount, long[] ids,String currentUserAccount);

    /**
     * 校验权限
     * @param userAuths 要校验的权限集合
     * @return true则验证通过，false则验证失败
     */
    boolean checkAuth(List<UserAuth> userAuths);
}
