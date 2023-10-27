package com.yq.builder;

/**
 * 指挥者类
 */
public class Director {
    public static  void  createPhone(Builder builder){
        builder.cpu();
        builder.mainBoard();
        builder.memory();
        builder.screen();
        builder.build();
    }
}
