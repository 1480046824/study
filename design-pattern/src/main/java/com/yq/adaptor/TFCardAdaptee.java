package com.yq.adaptor;

/**
 * 适配者类
 */
public class TFCardAdaptee {
    /**
     * 读取TF卡
     * @return String
     */
    public String read(){
        return "TFCard read message success";
    }
    /**
     * 给TF卡写入
     * @param msg
     */
    void wired(String msg){
        System.out.println("TFCard wired :" + msg);
    }
}
