package com.yq.builder;

/**
 * 模式拓展：当一个类构造器传入很多参数时，可以使用构建器模式进行重构
 */
public class PatternExpansion {
    private String cpu;
    private String mainBoard;
    private String memory;
    private String screen;
    private PatternExpansion(Builder builder){
        this.cpu = builder.cpu;
        this.mainBoard = builder.mainBoard;
        this.memory = builder.memory;
        this.screen = builder.screen;
    }
    public static class Builder{
        private String cpu;
        private String mainBoard;
        private String memory;
        private String screen;
        public  Builder cpu(String cpu){
            this.cpu = cpu;
            return this;
        }
        public Builder mainBoard(String mainBoard){
            this.mainBoard = mainBoard;
            return this;
        }
        public Builder memory(String memory){
            this.memory = memory;
            return this;
        }
        public Builder screen(String screen){
            this.screen = screen;
            return this;
        }
        public PatternExpansion createPhone(){
            return new PatternExpansion(this);
        }
    }

    @Override
    public String toString() {
        return "PatternExpansion{" +
                "cpu='" + cpu + '\'' +
                ", mainBoard='" + mainBoard + '\'' +
                ", memory='" + memory + '\'' +
                ", screen='" + screen + '\'' +
                '}';
    }
}
