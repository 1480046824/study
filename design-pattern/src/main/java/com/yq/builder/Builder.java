package com.yq.builder;

/**
 * 抽象建造者
 */
public abstract class Builder {

    protected abstract void cpu();
    protected abstract void memory();
    protected abstract void screen();
    protected abstract void mainBoard();

    protected abstract Builder build();
}
