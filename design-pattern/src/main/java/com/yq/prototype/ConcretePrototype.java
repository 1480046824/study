package com.yq.prototype;

import java.io.Serializable;

/**
 * 具体原型类
 */
public class ConcretePrototype implements Cloneable, Serializable {
    /*private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
*/
    public ConcretePrototype() {
        System.out.println("创建对象");
    }
    private Study study;

    public Study getStudy() {
        return study;
    }

    public void setStudy(Study study) {
        this.study = study;
    }

    @Override
    protected ConcretePrototype clone() throws CloneNotSupportedException {
        System.out.println("克隆完成");
        return (ConcretePrototype) super.clone();
    }
}
