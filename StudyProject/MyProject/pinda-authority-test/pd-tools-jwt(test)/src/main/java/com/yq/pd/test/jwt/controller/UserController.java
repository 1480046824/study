package com.yq.pd.test.jwt.controller;

import com.yq.pd.tools.jwt.server.utils.JwtTokenServerUtils;
import com.yq.pd.tools.jwt.utils.JwtUserInfo;
import com.yq.pd.tools.jwt.utils.Token;
import com.yq.pd.tools.user.annotation.LoginUser;
import com.yq.pd.tools.user.pojo.SysUser;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
@Slf4j
public class UserController {

    @Autowired
    private JwtTokenServerUtils jwtTokenServerUtils;

    @GetMapping
    public Token login(@LoginUser SysUser user){
        String userName = "admin";
        String password = "admin123";
        //查询数据库进行用户名密码校验...
        log.warn("用户参数自动注入：{}",user);
        //如果校验通过，则为客户端生成jwt令牌
        JwtUserInfo jwtUserInfo = new JwtUserInfo();
        jwtUserInfo.setName(userName);
        jwtUserInfo.setOrgId(10L);
        jwtUserInfo.setUserId(1L);
        jwtUserInfo.setAccount(userName);
        jwtUserInfo.setStationId(20L);
        Token token = jwtTokenServerUtils.generateUserToken(jwtUserInfo, null);

        //实际应该是在过滤器中进行jwt令牌的解析
        JwtUserInfo userInfo = jwtTokenServerUtils.getUserInfo(token.getToken());
        System.out.println(userInfo);
        return token;
    }
}
