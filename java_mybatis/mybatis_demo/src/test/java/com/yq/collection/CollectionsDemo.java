package com.yq.collection;

import com.yq.mybatis.Brand;

import java.util.*;

public class CollectionsDemo {
    public static void main(String[] args) {
        List<String> list = new ArrayList();
        Collections.addAll(list,"zhangan","liusi1","liyujie","huangfeihong1");
        System.out.println(list);
        Collections.shuffle(list);
        System.out.println(list);
        Brand brand = new Brand();
        brand.setId(3);
        brand.setDescription("xaioliuyouxianzherengongsh1i");
        brand.setBrandName("xiuaoliu");
        Brand brand2 = new Brand();
        brand2.setId(2);
        brand2.setDescription("liyunyouxianzherengongsh1i");
        brand2.setBrandName("liyun");
        Brand brand3 = new Brand();
        brand3.setId(1);
        brand3.setDescription("xfeiuyan1gyouxianzherengongsh1i");
        brand3.setBrandName("xfeiyang");
        List<Brand> objects = new ArrayList<>();
        Collections.addAll(objects,brand,brand2,brand3);
        System.out.println("排序前:"+ objects);
        Collections.sort(objects, new Comparator<Brand>() {
            @Override
            public int compare(Brand o1, Brand o2) {
                return Integer.compare(o1.getId(),o2.getId());
            }
        } );
        System.out.println("排序后:"+ objects);

    }
}
