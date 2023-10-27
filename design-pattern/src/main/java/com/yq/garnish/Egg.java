package com.yq.garnish;

/**
 * 具体装饰类
 */
public class Egg extends Garnish{
    public Egg(FastFood fastFood) {
        super(fastFood);
    }

    @Override
    public Float cost() {
        getFastFood().setPrice(getFastFood().getPrice() + new Float(2.0));
        return getFastFood().getPrice();
    }

    @Override
    public String Desc() {
        getFastFood().setDesc(getFastFood().getDesc() + "鸡蛋");
        return getFastFood().getDesc();
    }
}
