package com.yq.luckdraw.service.impl;

import com.yq.luckdraw.mapper.AuthMapper;
import com.yq.luckdraw.mapper.UserAuthMapper;
import com.yq.luckdraw.pojo.Auth;
import com.yq.luckdraw.pojo.UserAuth;
import com.yq.luckdraw.service.UserAuthService;
import com.yq.luckdraw.utils.exception.BusinessException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
@Service
@Transactional
public class UserAuthServiceImpl implements UserAuthService {

    @Autowired
    private UserAuthMapper userAuthMapper;
    @Autowired
    private AuthMapper authMapper;

    @Override
    public List<Auth> selectAuthByUserAccount(String userAccount) {
         List<Long> authIds = userAuthMapper.selectByUserAccount(userAccount);
         List<Auth> authList = new ArrayList<>();
        for (Long authId : authIds) {
            authList.add(authMapper.selectByAuthId(authId));
        }
        return authList;
    }

    @Override
    public boolean updateAuthByUserAccount(String userAccount, long[] ids,String currentUserAccount) {
        //删除原本用户对应的用户权限
        userAuthMapper.deleteByUserAccount(userAccount);
        //添加新的权限
        for (long id : ids) {
            //判断当前账号有没有赋予权限
            if(userAuthMapper.selectByUserAccountAndAuthId(currentUserAccount,id).getUserAuthClass() == 1){
                throw new BusinessException("当前登录用户没有赋予权限（权限id："+id+")");
            }
            //赋予权限
            if(userAuthMapper.addUserAuth(new UserAuth(null,userAccount,id,UserServiceImpl.EXECUTE_AUTH_CLASS)) < 0){
                throw new BusinessException("添加用户权限失败（权限id："+id+" 用户账号："+userAccount+")");
            }
        }
        return true;
    }

    @Override
    public boolean checkAuth(List<UserAuth> userAuths) {
        //获取当前账号对应所有权限
        for (UserAuth userAuth : userAuths) {
            //判断当前账号有没有执行权限
            UserAuth currentUserAuth =  userAuthMapper.selectByUserAccountAndAuthId(userAuth.getUserAccount(),userAuth.getAuthId());
            if(currentUserAuth == null || currentUserAuth.getUserAuthClass() == 2){
                throw new BusinessException("当前登录用户没有执行权限（权限id："+userAuth.getAuthId()+")");
            }
        }
        return true;
    }
}
