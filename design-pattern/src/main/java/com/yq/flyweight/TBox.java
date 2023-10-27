package com.yq.flyweight;

/**
 * 具体享元模型
 */
public class TBox extends AbstractBox {
    @Override
    protected String getShape() {
        return "TBox";
    }

    @Override
    public void display(String color) {
        super.display(color);
    }
}
