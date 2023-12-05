package com.xc.base.utils;

import lombok.Data;

/**
 * @Description: 统一结果返回类
 */
@Data
public class Result {
    private Integer code;
    private Object data;
    private String msg;

    public static Result success(Object data){
        Result result = new Result();
        result.setCode(1);
        result.setMsg("");
        result.setData(data);
        return result;
    }
    public static Result fail(String message){
        Result result = new Result();
        result.setCode(0);
        result.setData(null);
        result.setMsg(message);
        return result;
    }
}
