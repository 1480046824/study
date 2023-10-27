package com.yq.builder;

/**
 * 具体建造类
 */
public class SanxingBuilder extends Builder {
    @Override
    protected void cpu() {
        System.out.println("晓龙888");
    }

    @Override
    protected void memory() {
        System.out.println("8+128");
    }

    @Override
    protected void screen() {
        System.out.println("三星");
    }

    @Override
    protected void mainBoard() {
        System.out.println("sanxing");
    }

    @Override
    protected Builder build() {
        return this;
    }
}
