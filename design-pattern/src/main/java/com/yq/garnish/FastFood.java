package com.yq.garnish;

/**
 * 抽象构件类
 */
public abstract class FastFood {
    private  Float price;
    private String desc;

    public FastFood() {
    }

    public FastFood(Float price, String desc) {
        this.price = price;
        this.desc = desc;
    }

    public Float getPrice() {
        return price;
    }

    public void setPrice(Float price) {
        this.price = price;
    }

    public String getDesc() {
        return desc;
    }

    public void setDesc(String desc) {
        this.desc = desc;
    }

    //计算价钱
    public abstract Float cost();
    //描述
    public abstract String Desc();
}
