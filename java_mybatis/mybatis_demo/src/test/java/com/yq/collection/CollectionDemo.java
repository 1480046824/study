package com.yq.collection;

import com.yq.mybatis.Test1;

import java.util.*;


public class CollectionDemo {
    public static void main(String[] args) {
        Collection<Test1> collection=new ArrayList();
        //新建对象1
        Test1 test1 = new Test1();
        test1.setId(1);
        test1.setMath(54.6);
        test1.setName("邢哥");
        test1.setPassword("123");
        //新建对象2
        Test1 test2 = new Test1();
        test1.setId(2);
        test1.setMath(94.6);
        test1.setName("五点");
        test1.setPassword("673");
        //新建对象3
        Test1 test3= new Test1();
        test1.setId(3);
        test1.setMath(44.0);
        test1.setName("无尽殴打h");
        test1.setPassword("67378");
        collection.add(test1);
        collection.add(test2);
        collection.add(test3);
        System.out.println(collection);
        System.out.println("--------------------------------------------------");
        //迭代器遍历collection集合
        Iterator iterator = collection.iterator();
        while(iterator.hasNext()){
            System.out.println(iterator.next());
        }
        System.out.println("--------------------------------------------------");
        //forEach遍历
        for (Object foreach : collection) {
            System.out.println(foreach);
        }
        System.out.println("--------------------------------------------------");
        //lambda循环
       //collection.forEach(lambda -> System.out.println(lambda));
       /* collection.forEach(new Consumer<Test1>() {
            @Override
            public void accept(Test1 lambda) {
                System.out.println(lambda);
            }
        });*/
       collection.forEach(System.out::println);
        System.out.println("--------------------------------------------------");
        Test1[] arrays={test1,test2,test3};
        System.out.println(Arrays.toString(arrays));
        System.out.println("--------------------------------------------------");
        int[] ints={2,56,8,3};
        System.out.println(ints);
        System.out.println("--------------------------------------------------");
        System.out.println("--------------------------------------------------");
        ArrayList<Integer> strings1 = new ArrayList<>();
        strings1.add(2);
        strings1.add(3);
        strings1.add(3);
        strings1.add(4);
        strings1.add(5);
        LinkedList<String> strings2 = new LinkedList<>();
        strings2.add("2第四可子弹");
        strings2.add("2第3可子弹");
        strings2.add("2第2可子弹");
        strings2.add("2第1可子弹");
        ArrayList<String> strings3 =new ArrayList<>();
        strings3.add("3第四可子弹");
        strings3.add("3第3可子弹");
        strings3.add("3第2可子弹");
        strings3.add("3第1可子弹");
      //  System.out.println(strings1);
       /* Iterator<Integer> iterator1 = strings1.iterator();
        while (iterator1.hasNext()) {
            Integer next = iterator1.next();
            if(next==3){iterator1.remove();}
            System.out.println(next);
        }
        System.out.println(strings1);*/
      /*  for (Integer integer : strings1) {
            if(integer==3){strings1.remove(integer);}
        }
        System.out.println(strings1);*/
    for(int i=0;i<strings1.size();i++){
        Integer integer = strings1.get(i);
        if(integer.equals(3)){strings1.remove(integer);}
        }
        System.out.println(strings1);
    }


}
