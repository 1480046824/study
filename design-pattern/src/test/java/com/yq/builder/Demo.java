package com.yq.builder;

import org.junit.jupiter.api.Test;

/**
 * 构建者模式 测试
 */
public class Demo {
    @Test
    public void builderPhone(){
        Director.createPhone(new SanxingBuilder());
    }
}
