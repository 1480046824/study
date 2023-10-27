package com.yq.controller;

import javax.servlet.ServletContextEvent;
import javax.servlet.annotation.WebListener;

@WebListener
public class ServletContextListener implements javax.servlet.ServletContextListener {
    public void contextInitialized(ServletContextEvent servletContextEvent) {
        //资源加载
        System.out.println("contextInitialized...");
    }

    public void contextDestroyed(ServletContextEvent servletContextEvent) {
        //释放资源
    }
}
