package com.yq.group;

/**
 * 组合模式：叶子节点
 */
public class MenuItem extends MenuComponent{
    public MenuItem(String name, Integer level) {
        super(name, level);
    }

    @Override
    public void getMenus() {
        for (Integer i = 0;i < level;i++){
            System.out.print("--");
        }
        System.out.println(name);
    }
}
