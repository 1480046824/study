package com.yq.exception;

import org.junit.Test;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

/**
 * 运行时异常示例
 */
public class RuntimeException {
    @Test
    //数组索引异常(ArrayIndexOutOfBoundsException)
    public void arrayIndexOutOfBounds() {
        int[] i = {1, 2, 3};
        System.out.println(i[0]);
        System.out.println(i[1]);
        System.out.println(i[2]);

        //制造一个数组索引异常
        System.out.println(i[3]);
    }

    //空指针异常(NullPointerException )
    @Test
    public void nullPointer() {
        //制造一个空指针异常
        String i = null;
        i.toString();
    }

    //数字转换异常(NumberFormatException)
    @Test
    public void numberFormat() {
        //把字符串转化为数字
        String i = "123";
        int i1 = Integer.parseInt(i);
        System.out.println(i1);
        //制造一个数字转换异常
        String a = "123abc";
        int a1 = Integer.parseInt(a);
        System.out.println(a1);
    }

    //算数异常(ArithmeticException)
    @Test
    public void arithmetic() {
        int i = 1 / 0;
    }
    //类型转换异常(ClassCastException)
    @Test
    public void a(){
    Object obj=new String();
        //制造一个类型转换异常
    Integer i=(Integer) obj;
    }
}
