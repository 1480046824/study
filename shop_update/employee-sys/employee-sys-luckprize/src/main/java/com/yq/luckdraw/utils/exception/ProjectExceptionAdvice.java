package com.yq.luckdraw.utils.exception;


import com.yq.luckdraw.utils.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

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
        // 获取校验结果，遍历获取捕获到的每个校验结果
        List<FieldError> fieldErrors = result.getFieldErrors();
       StringBuffer list =  new StringBuffer();
        for (FieldError fieldError : fieldErrors) {
            list.append(fieldError.getDefaultMessage()+";");
        }
        log.info("数据校验异常(MethodArgumentNotValidException)：{}：{} {}",e.fillInStackTrace().getClass(),list.toString(),e.getStackTrace());
        return Result.fail(list.toString());
    }
    @ExceptionHandler(ConstraintViolationException.class)
    public Result exception(ConstraintViolationException e){

        Set<ConstraintViolation<?>> violations = e.getConstraintViolations();
        String message = violations.stream().map(ConstraintViolation::getMessage).collect(Collectors.joining(";"));
        log.info("数据校验异常(ConstraintViolationException)：{}：{} {}",e.fillInStackTrace().getClass(),message,e.getStackTrace());
        return Result.fail(message);
    }

    /**
     * 处理权限异常
     * @param e
     * @return
     */
    @ExceptionHandler(UnauthorizedException.class)
    public Result exception(UnauthorizedException e){
        log.info("权限异常：{}：{} {}",e.fillInStackTrace().getClass(),e.getMessage(),e.getStackTrace());
        return Result.fail(e.getMessage());
    }

    /**
     * 处理业务异常
     */
    @ExceptionHandler(BusinessException.class)
    public Result exception(BusinessException e){
        log.info("业务异常：{}：{} {}",e.fillInStackTrace().getClass(),e.getMessage(),e.getStackTrace());
        return Result.fail(e.getMessage());
    }

    /**
     * 处理系统异常
     */
    @ExceptionHandler(SystemException.class)
    public Result exception(SystemException e){
        log.info("业务异常：{}：{} {}",e.fillInStackTrace().getClass(),e.getMessage(),e.getStackTrace());
        return Result.fail(e.getMessage());
    }
//    /**
//     * 未知异常处理
//     * @param e
//     * @return
//     */
//    @ExceptionHandler(RuntimeException.class)
//    public Result exception(RuntimeException e){
//        log.info("未知异常：{}：{} {}",e.fillInStackTrace().getClass(),e.getMessage(),e.getStackTrace());
//        return Result.fail("系统异常，请稍后再试");
//    }
}
