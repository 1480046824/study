package com.yq.pd.tools.swagger2.controller.account;


import com.yq.pd.tools.swagger2.pojo.Account;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/account")
@Api(value = "账户接口",tags = "账户接口")
public class AccoutController {

    @GetMapping
    @ApiOperation("根据id查询账户")
    public String selectById(Account use){
        return use.toString();
    }
}
