package com.yq.luckdraw.controller;

import com.yq.luckdraw.pojo.User;
import com.yq.luckdraw.service.UserService;
import com.yq.luckdraw.utils.Result;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/**
 * @Classname UserController
 * @Description 用户接口类
 * @Date 2023/10/30 10:24
 * @Created by Administrator
 */
@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;

    /**
     * 用户登录接口
     * @param user 用户类
     * @return 返回统一结果处理类
     */
    @PostMapping("/login")
    public Result login(@RequestBody User user){
        if(!userService.login(user)){
            return Result.fail("登录失败");
        };
        return Result.success(null);
    }

    /**
     * 用户退出
     * @param userId 用户id
     * @return 返回统一结果处理类
     */
    @PostMapping("/logout")
    public Result logout(Long userId){
        return null;
    }
    /**
     * 用户抽奖
     *
     * @param user 用户类
     * @return 返回统一结果处理类(data : 抽中的奖品对象 （ Prize类 ）)
     */
    @GetMapping
    @ApiOperation("用户抽奖接口")
    public Result luckDraw(@RequestBody User user) {
        return null;
    }

    /**
     * 用户更新
     * @param user
     * @return
     */
    @PutMapping("/update")
    public Result updateUser(@RequestBody User user){
        return null;
    }
}
