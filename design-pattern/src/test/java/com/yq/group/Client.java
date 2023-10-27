package com.yq.group;

import org.junit.jupiter.api.Test;

/**
 * 分组模式 测试
 */
public class Client {
    @Test
    public void test(){
        MenuComponent menuComponent = new Menu("java", 1);
        MenuComponent menu1 = new MenuItem("javaScript", 2);
        MenuComponent menu2 = new Menu("SpringBoot", 2);
        MenuComponent menu3 = new Menu("SpringCloud", 2);
        MenuComponent menu4 = new Menu("SpringMVC", 2);
        MenuComponent menuItem1 = new MenuItem("SpringBoot-NoSql", 3);
        MenuComponent menuItem2 = new MenuItem("SpringBoot-Sql", 3);
        MenuComponent menuItem3 = new MenuItem("SpringBoot-MQ", 3);
        MenuComponent menuItem4 = new MenuItem("SpringCloud-Nacos", 3);
        MenuComponent menuItem5 = new MenuItem("SpringCloud-redis", 3);
        MenuComponent menuItem6 = new Menu("SpringMVC-servlet", 3);
        menuComponent.add(menu1);
        menuComponent.add(menu2);
        menuComponent.add(menu3);
        menuComponent.add(menu4);
        menu2.add(menuItem1);
        menu2.add(menuItem2);
        menu2.add(menuItem3);
        menu3.add(menuItem4);
        menu3.add(menuItem5);
        menu4.add(menuItem6);
        menuComponent.getMenus();

    }

}
