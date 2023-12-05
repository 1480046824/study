package com.yq.luckdraw.controller;

import com.yq.luckdraw.utils.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Classname ErrorMsgController
 * @Description 错误信息controller接口
 * @Date 2023/11/20 16:33
 * @Created by Administrator
 */
@RestController
@RequestMapping("/error")
@Slf4j
public class ErrorMsgController {
    @GetMapping
    public Result errorMsg(String msg){
        log.error("前端返回错误信息：{}",msg);
        return null;
    }
}
