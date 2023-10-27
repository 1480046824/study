package com.yq.service;

import com.yq.dao.UserMapper;
import com.yq.pojo.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserMapper userMapper;
    public boolean addUserService(User user){
        User result = userMapper.selectByUsername(user);
        if(result==null){
            //账号名还没被注册
            userMapper.add(user);
        }
        return result==null;
    }
}
