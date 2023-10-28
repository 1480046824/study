package com.yq.shop.common;

import com.yq.shop.utils.Result;
import com.yq.shop.utils.UnauthorizedException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

/**
 * 全局异常处理类
 */
@RestControllerAdvice
@Slf4j
public class ProjectExceptionAdvice {
    /**
     * 处理数据校验异常
     * @param e
     * @return
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public Result exception(MethodArgumentNotValidException e){
        BindingResult result = e.getBindingResult();
        Map<String, String> map = new HashMap<>();
        // 获取校验结果，遍历获取捕获到的每个校验结果
        result.getFieldErrors().forEach(item ->{
            // 存储得到的校验结果
            map.put(item.getField(), item.getDefaultMessage());
        });
        return Result.fail(map);
    }

    /**
     * 处理权限异常
     * @param e
     * @return
     */
    @ExceptionHandler(UnauthorizedException.class)
    public Result exception(UnauthorizedException e){
        log.debug("{}",e.getStackTrace());
        return Result.fail(e.getMessage());
    }
}
