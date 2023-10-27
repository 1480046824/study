package com.yq.pd.test.dozer.controller;

import com.yq.pd.test.dozer.pojo.UserDto;
import com.yq.pd.test.dozer.pojo.UserEntity;
import com.yq.pd.tools.dozer.DozerUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dozer")
public class DozerController {
    @Autowired
    private DozerUtils dozerUtils;
    @GetMapping
    public UserEntity mapper(){
        UserDto userDto = new UserDto();
        userDto.setId("1122");
        userDto.setAddress("1122");
        userDto.setBirthday("2002-12-13");
        return dozerUtils.map(userDto,UserEntity.class);
    }
}
