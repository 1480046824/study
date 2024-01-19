package com.xc.base.execption;

import com.xc.base.utils.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * @CLassName :   GlobalExceptionHandler
 * @description : 全局异常处理器
 * @Date :  2023/12/7 18:33
 * @Created BxSmecta
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {
    /**
     * 处理数据校验异常
     * @param e
     * @return
     */
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)//状态码返回500
    @ExceptionHandler(MethodArgumentNotValidException.class)//捕获MethodArgumentNotValidException异常
    public Result exception(MethodArgumentNotValidException e){
        BindingResult result = e.getBindingResult();
        // 获取校验结果，遍历获取捕获到的每个校验结果
        List<FieldError> fieldErrors = result.getFieldErrors();
        StringBuffer list =  new StringBuffer();
        for (FieldError fieldError : fieldErrors) {
            list.append(fieldError.getDefaultMessage()+";");
        }
        log.error("数据校验异常：{}",list.toString(),e);
        return Result.fail(list.toString());
    }
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)//状态码返回500
    @ExceptionHandler(ConstraintViolationException.class)
    public Result exception(ConstraintViolationException e){

        Set<ConstraintViolation<?>> violations = e.getConstraintViolations();
        String message = violations.stream().map(ConstraintViolation::getMessage).collect(Collectors.joining(";"));
        log.error("数据校验异常 {}",message,e);
        return Result.fail(message);
    }


    /**
     * 处理所有异常
     * @param e
     * @return
     */
    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Result exception(Exception e) {
        log.error("【系统异常】{}",e.getMessage(),e);
        return Result.fail(CommonError.UNKOWN_ERROR.getErrMessage());
    }

    /**
     * 处理XuechengException异常
     * @param e
     * @return
     */
    @ExceptionHandler(XueChengException.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Result exception(XueChengException e) {
        log.error("【业务异常】{}",e.getErrMessage(),e);
        return Result.fail(e.getErrMessage());
    }
}
