package com.yq.group;

/**
 * 组合模式：树枝节点
 */
public class Menu extends MenuComponent {
    public Menu(String name, Integer level) {
        super(name, level);
    }

    @Override
    public void add(MenuComponent menu) throws UnsupportedOperationException {
        super.add(menu);
    }

    @Override
    public void delete(MenuComponent menu) throws UnsupportedOperationException {
        super.delete(menu);
    }

    @Override
    public void getMenus() {
        for (Integer i = 0;i < level;i++){
            System.out.print("--");
        }
        //打印菜单项
        System.out.println(name);
        //打印子菜单或子菜单项
        for (MenuComponent menuComponent : menuComponentList) {
           menuComponent.getMenus();
        }
    }
}

