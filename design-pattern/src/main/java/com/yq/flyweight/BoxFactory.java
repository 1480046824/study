package com.yq.flyweight;

/**
 * 享元工厂
 */
public class BoxFactory {
    private static BoxFactory boxFactory = new BoxFactory();
    private LBox lBox;
    private OBox oBox;
    private TBox tBox;

    public BoxFactory() {
        lBox = new LBox();
        oBox = new OBox();
        tBox = new TBox();
    }

    //获取单例的BoxFactory对象
    public static  BoxFactory getBoxFactory(){
        return boxFactory;
    }
    //根据key值创建对应的Box对象
    public AbstractBox createBox(String key){
        AbstractBox box = null;
        if ("lBox".equals(key)) {
            return box = lBox;
        }
        else if("oBox".equals(key)){
            return box = oBox;
        }else if("tBox".equals(key)) {
            return box = tBox;
        }
        return box;
    }
}