package com.yq.garnish;

/**
 * 抽象装饰类
 **/
public abstract class Garnish extends FastFood{
    private FastFood fastFood;

    public Garnish() {
    }

    public Garnish(FastFood fastFood) {
        super(fastFood.getPrice(),fastFood.getDesc());
        this.fastFood = fastFood;
    }

    public FastFood getFastFood() {
        return fastFood;
    }

    public void setFastFood(FastFood fastFood) {
        this.fastFood = fastFood;
    }
}
