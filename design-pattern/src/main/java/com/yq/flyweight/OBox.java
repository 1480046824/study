package com.yq.flyweight;

/**
 * 具体享元模型
 */
public class OBox extends AbstractBox{
    @Override
    protected String getShape() {
        return "OBox";
    }


   public void display(String color) {
        System.out.println("模块类型："+getShape()+"---"+"模块颜色："+color);
    }
}
