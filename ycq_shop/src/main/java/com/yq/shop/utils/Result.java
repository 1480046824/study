package com.yq.shop.utils;

import lombok.Data;

/**
 * 通用返回结果
 */
@Data
public class Result<T> {
    private Integer code; // 响应编码
    private String msg; // 响应提示消息
    private T result; // 响应内容

    public Result() {

    }

    public Result(Integer code, String msg, T result) {
        this.code = code;
        this.msg = msg;
        this.result = result;
    }

    /**
     * 返回结果成功
     * @param result
     * @return
     */
    public static Result success(Object result) {
        return new Result<>(10000, "success", result);
    }

    /**
     * 返回结果失败
     * @param result
     * @return
     */
    public static Result fail(Object result) {
        return new Result<>(10001, "fail", result);
    }
}
