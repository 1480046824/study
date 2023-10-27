package com.yq.prototype;

import org.junit.jupiter.api.Test;

import java.io.*;

/**
 * 访问类
 */
public class Demo {
    /**
     * 浅克隆
     * @throws Exception
     */
    @Test
    public void test1() throws Exception {
        ConcretePrototype cp = new ConcretePrototype();
        Study study = new Study();
        study.setAge(666);
        study.setName("aaaa");
        cp.setStudy(study);
        ConcretePrototype cp1 = cp.clone();
        Study study1 = cp1.getStudy();
        study1.setName("bbbbb");
        System.out.println(cp.getStudy().getName());
        System.out.println(cp1.getStudy().getName());
        System.out.println(cp == cp1);
    }
    /**
     * 深克隆
     */
    @Test
    public void test2() throws Exception {
        ConcretePrototype cp = new ConcretePrototype();
        Study study = new Study();
        study.setAge(666);
        study.setName("aaaa");
        cp.setStudy(study);

        //创建对象输出流
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("E:\\idea\\objects\\"));
        oos.writeObject(cp);
        oos.close();
        //创建对象输入流
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("E:\\idea\\objects\\"));
        ConcretePrototype cp1 = (ConcretePrototype)ois.readObject();
        ois.close();

        Study study1 = cp1.getStudy();
        study1.setName("bbbbb");
        System.out.println(cp.getStudy().getName());
        System.out.println(cp1.getStudy().getName());
        System.out.println(cp == cp1);
    }
}
