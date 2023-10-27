package com.yq.appearance;

/**
 * 外观模式：外观角色
 */
public class SmartApplianceFacade {
    private Light light ;
    private TV tv;
    private AirCondition airCondition;

    public SmartApplianceFacade(){
        light = new Light();
        tv = new TV();
        airCondition = new AirCondition();
    }
    //控制一键打开或关闭
    public void say(String mes){
        if(mes.contains("打开")){
            on();
        }else if(mes.contains("关闭")){
            off();
        }else{
            System.out.println("没听清！！！");
        }
    }
    //一键打开
    private void on(){
        light.on();
        tv.on();
        airCondition.on();
    }
    //一键关闭
    private void off(){
        light.off();
        tv.off();
        airCondition.off();
    }

}
