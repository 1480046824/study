package com.yq.garnish;

/**
 * 具体构建类
 */
public class FriedRice extends FastFood {

    @Override
    public Float cost() {
        return new Float(12.0);
    }

    @Override
    public String Desc() {
        return "炒米";
    }
}
