package com.yq.group;

import java.util.ArrayList;
import java.util.List;

/**
 * 组合模式：抽象根节点
 */
public abstract class MenuComponent {
    protected String name;
    protected Integer level;
    protected List<MenuComponent> menuComponentList = new ArrayList<>();
    //添加菜单
    public  void add(MenuComponent menu) throws UnsupportedOperationException{
        menuComponentList.add(menu);
    }
    //删除菜单
    public  void delete(MenuComponent menu)throws UnsupportedOperationException{
        menuComponentList.remove(menu);
    }
    //遍历菜单
    public abstract void getMenus();

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getLevel() {
        return level;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }

    public MenuComponent() {
    }

    public MenuComponent(String name, Integer level) {
        this.name = name;
        this.level = level;
    }
}
