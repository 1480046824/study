package com.yq.garnish;

/**
 * 具体装饰类
 */
public class Bacon extends Garnish{
    public Bacon(FastFood fastFood) {
        super(fastFood);
    }

    @Override
    public Float cost() {
        System.out.println("");
        getFastFood().setPrice(getFastFood().getPrice()+ new Float(5.0));
        return getFastFood().getPrice();
    }

    @Override
    public String Desc() {
        getFastFood().setDesc(getFastFood().getDesc() + "培根");
        return getFastFood().getDesc();
    }
}
