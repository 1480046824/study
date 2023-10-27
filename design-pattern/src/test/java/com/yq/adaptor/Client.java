package com.yq.adaptor;

import org.junit.jupiter.api.Test;


public class Client {

    public void insertionSDCard(SDCardTarget sdct,String msg){
        sdct.wiredForSD(msg);
        String readForSD = sdct.readForSD();
        System.out.println(readForSD);
    }

//    /**
//     * 类适配器模式 测试
//     */
//    @Test
//    public void test() {
//        insertionSDCard(new TFAdaptorSdAdapter(), "666");
//    }
    /**
     * 对象适配器模式 测试
     */
    @Test
    public void test() {
        insertionSDCard(new TFAdaptorSdAdapter(new TFCardAdaptee()), "666");
    }
}
