package com.yq.collection;

import java.util.*;

public class MapDemo {

        public static void main(String[] args) {
            //创建一个Map
            //HashMap继承了一个实现Map接口的类；AbstractMap<K,V>
            Map<String,String> map = new HashMap<>();
            //添加符合要求的健值存入map
            map.put("A","a");
            map.put("B","b");
            Map<String,String> map1 = new HashMap<>();
            map1.put("C","c");
            map1.put("D","d");
            map1.put("E","e");
            //将另一个Map存入当前map
            map.putAll(map1);
            //删除key对应的健值对
            map.remove("B");
            //修改已存在的key对应的值
            //【因为map的key是不能重复的，所以传入两个相同的key，value值会覆盖】
            map.put("A","aa");
            //查询Map键值对个数
            int size = map.size();
            //判断当前map是否为null
            boolean isempty = map.isEmpty();
            //判断指定的key是否存在
            boolean containskey = map.containsKey("A");
            //判断指定的value是否存在
            boolean containsValue = map.containsValue("a");
            //返回Map里面所有的Key ，返回类型为Set集合
            Set<String> key = map.keySet();
            //返回Map里面所有的value，返回类型为Collection集合；
            Collection collection = map.values();
            System.out.println("---------------------------------------------------------");
            //lambda遍历
            Map<String,Integer> map2 = new HashMap<>();
            map2.put("xiaohjau",11);
            map2.put("zzzzzz",99);
            map2.put("aaaaaa",00);
            map2.put("qqqqq",01);
            System.out.println(map2);
          /*  map2.forEach(new BiConsumer<String, Integer>() {
                @Override
                public void accept(String k, Integer v) {
                    System.out.println(k+"=====>"+v);
                }
            });*/
            map2.forEach((k ,v) -> System.out.println(k+"=====>"+v) );
            System.out.println("-----------------------------------------------------");
            //获取全部key通过key遍历Map集合
            Set<String> strings = map2.keySet();
            for (String string : strings) {
                System.out.println(string+"===>"+ map2.get(string));
            }
            System.out.println("-----------------------------------------");
            //通过键值对来遍历
            Set<Map.Entry<String, Integer>> entries = map2.entrySet();
            for (Map.Entry<String, Integer> entry : entries) {
                String key1 = entry.getKey();
                Integer value1 = entry.getValue();
                System.out.println(key1+"====>"+value1);
            }
        }
    }


