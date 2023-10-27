package com.yq.builder;

/**
 * 具体建造类
 */
public class VivoBuilder extends Builder {

    @Override
    protected void cpu() {
        System.out.println("联科9000");
    }

    @Override
    protected void memory() {
        System.out.println("13+256");
    }

    @Override
    protected void screen() {
        System.out.println("vivo");
    }

    @Override
    protected void mainBoard() {
        System.out.println("vivo");
    }

    @Override
    protected Builder build() {
        return this;
    }
}
