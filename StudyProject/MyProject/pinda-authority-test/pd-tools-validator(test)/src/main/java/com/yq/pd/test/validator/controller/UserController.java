package com.yq.pd.test.validator.controller;

import com.yq.pd.test.validator.pojo.User;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.constraints.NotBlank;

@RestController
@RequestMapping("/validator")
//开启数据校验
@Validated
public class UserController {
    //简单数据校验
    @GetMapping
    public String validatorParam(@NotBlank(message = "id不能为空") String id){
        return "11111";
    }
    //引用类型校验
    @PostMapping
    public User validatorParam2(@Validated User user){
        return user;
    }
}
