package com.yq.builder;

import org.junit.jupiter.api.Test;

/**
 * 构建者模式-模式拓展 测试
 */
public class Demo1 {
    @Test
    public void builderPhone(){
        PatternExpansion phone =new PatternExpansion.Builder()
                .cpu("A14")
                .mainBoard("iphone")
                .createPhone();

        System.out.println(phone);
    }

}
