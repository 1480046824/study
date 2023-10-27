package com.yq.flyweight;

/**
 * 抽象享元角色
 */
public abstract class AbstractBox {
    //获取模式
    protected abstract String getShape();
    //指定颜色
    public void display(String color) {
        System.out.println("模块类型：" + getShape() + "---" + "模块颜色：" + color);
    }
}
