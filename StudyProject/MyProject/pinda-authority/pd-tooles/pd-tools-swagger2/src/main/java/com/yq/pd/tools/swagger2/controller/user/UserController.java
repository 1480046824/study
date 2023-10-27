package com.yq.pd.tools.swagger2.controller.user;

import com.yq.pd.tools.swagger2.pojo.User;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
@Api(value = "用户接口",tags = "用户接口")
public class UserController {

    @GetMapping
    @ApiOperation("根据id查询用户")
    public String selectById(User use){
        return use.toString();
    }
}
