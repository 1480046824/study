package com.yq.appearance;

import org.junit.jupiter.api.Test;

/**
 * 外观模式 测试
 */
public class Client {
    @Test
    public void test(){
        SmartApplianceFacade smartApplianceFacade = new SmartApplianceFacade();
        smartApplianceFacade.say("一键1打开");
        System.out.println("----------------------");
        smartApplianceFacade.say("一键关闭");
    }

}
