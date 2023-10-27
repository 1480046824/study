package com.yq.flyweight;

/**
 * 具体享元类
 */
public class LBox extends AbstractBox{
    @Override
    protected String getShape() {
        return "LBox";
    }


    public void display(String color) {
        System.out.println("模块类型："+getShape()+"---"+"模块颜色："+color);
    }
}
