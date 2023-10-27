package com.yq.userservice.controller;

import com.yq.userservice.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {
    @Autowired
    private UserService userService;

    /**
     * 根据id查询user
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    public String selectById(@PathVariable Long id){
        System.out.println("访问UserController: "+id);
        return userService.getById(id).toString();
    }
}
