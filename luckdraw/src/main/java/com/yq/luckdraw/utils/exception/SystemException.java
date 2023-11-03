package com.yq.luckdraw.utils.exception;

/**
 * @Classname SystemException
 * @Description 系统异常
 * @Date 2023/11/1 16:10
 * @Created by Administrator
 */
public class SystemException extends RuntimeException{
    public SystemException() {
    }

    public SystemException(String message) {
        super(message);
    }

    public SystemException(String message, Throwable cause) {
        super(message, cause);
    }
}
