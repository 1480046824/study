package com.yq.garnish;

import org.junit.jupiter.api.Test;

/**
 * 装配器模式 测试
 */
public class Client {
    @Test
    public void test(){
        FastFood firedNoodles = new FiredNoodles();
        System.out.println( firedNoodles.Desc()+firedNoodles.cost()+"元");

        firedNoodles = new Egg(firedNoodles);
       /* System.out.println(egg.Desc()+egg.cost()+"元");

        System.out.println(egg.Desc()+egg.cost()+"元");*/
        System.out.println(firedNoodles .Desc()+firedNoodles .cost()+"元");

        System.out.println(firedNoodles .Desc()+firedNoodles .cost()+"元");
        firedNoodles  = new Bacon(firedNoodles );
        System.out.println(firedNoodles .Desc()+firedNoodles .cost() + "元");
    }
}
