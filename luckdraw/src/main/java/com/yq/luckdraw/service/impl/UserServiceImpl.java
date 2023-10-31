package com.yq.luckdraw.service.impl;

import com.yq.luckdraw.mapper.UserMapper;
import com.yq.luckdraw.pojo.User;
import com.yq.luckdraw.service.UserService;
import com.yq.luckdraw.utils.exception.BusinessException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * @Classname UserServiceImpl
 * @Description
 * @Date 2023/10/31 11:01
 * @Created by Administrator
 */
@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserMapper userMapper;

    @Override
    public boolean login(User user) {
        //先判断是否是新用户，是则自动注册，不是则验证密码是否正确
        User newUser = userMapper.selectByAccount(user);
        if(newUser == null){
            //注册
            if(userMapper.addUser(user) <= 0){
                throw new BusinessException("新用户注册异常");
            }
        }else{
            //验证密码
            if(!user.getPassword().equals(newUser.getPassword())){
                throw new BusinessException("用户账号错误或密码错误");
            }
        }
        return true;
    }
}
