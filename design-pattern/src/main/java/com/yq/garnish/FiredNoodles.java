package com.yq.garnish;

/**
 * 具体构建类
 */
public class FiredNoodles extends FastFood {

    @Override
    public Float cost() {
        setPrice( new Float(10.0));
        return getPrice();
    }

    @Override
    public String Desc() {
        setDesc("炒面");
        return getDesc();
    }
}
