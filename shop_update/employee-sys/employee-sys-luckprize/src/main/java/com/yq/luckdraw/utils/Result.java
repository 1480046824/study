package com.yq.luckdraw.utils;

import lombok.Data;

/**
 * @Classname Result
 * @Description 统一结果处理类
 * @Date 2023/10/30 9:36
 * @Created by Administrator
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
        return  result;
    }
    public static Result fail(String message){
        Result result = new Result();
        result.setCode(0);
        result.setData("");
        result.setMsg(message);
        return result;
    }
}
