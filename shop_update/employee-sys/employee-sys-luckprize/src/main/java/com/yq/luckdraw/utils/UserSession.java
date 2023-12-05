package com.yq.luckdraw.utils;

import java.util.HashMap;

public class UserSession {
    public static HashMap<String, Object> hashMap ;

    static{
        hashMap= new HashMap<>();
    }

    /**
     * 设置属性
     * @param key
     * @param values
     */
    public static void setAttribute(String key,Object values) {
        hashMap.put(key,values);
    }

    /**
     * 根据key获取属性
     * @param key
     * @return
     */
    public static  Object getAttribute(String key) {
        return hashMap.get(key);
    }

    /**
     * 根据key删除属性
     * @param key
     */
    public static void removeAttribute(String key) {
        hashMap.remove(key);
    }
}
