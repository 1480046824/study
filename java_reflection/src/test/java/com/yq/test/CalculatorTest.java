package com.yq.test;


import junit.framework.Assert;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

public class CalculatorTest {
    //执行每个方法前都会执行这个方法;这个注解一般用于加载配置文件等操作
    @Before
    public void init(){
        System.out.println("init....");
    }
    //测试的方法执行完才会执行这个方法;一般用于清理资源
    @After
    public void close(){
        System.out.println("close....");
    }
    Calculator calculator = new Calculator();
    @Test
    public void addTest(){
        System.out.println("addTest...");
        int result= calculator.add(3, 1);
        Assert.assertEquals(4,result);
    }
    @Test
    public void sub(){
        System.out.println("sub...");
        int result = calculator.sub(3, 1);
Assert.assertEquals(2,result);
    }

}
