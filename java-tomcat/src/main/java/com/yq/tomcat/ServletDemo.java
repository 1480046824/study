package com.yq.tomcat;

import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import java.io.IOException;

/**
 * 快速入门
 */

@WebServlet("/demo1")
public  class ServletDemo implements Servlet {
    private ServletConfig servletConfig;
    //在Servlet实例化之后，Tomcat将调用init（）方法初始化这个对象，完成一些加载配置文件、创建连接等初始化工作。这个方法只调用一次。
    public void init(ServletConfig servletConfig) throws ServletException {
        this.servletConfig=servletConfig;
        System.out.println("init ...");
    }

    public ServletConfig getServletConfig() {
        return null;
    }
     //每次请求Servlet对象都用执行Servlet方法
    public void service(ServletRequest servletRequest, ServletResponse servletResponse) throws ServletException, IOException {
        System.out.println("servlet hello world...");
    }
    //返回创作者的信息
    public String getServletInfo() {
        return null;
    }
    //资源的释放
    public void destroy() {
        System.out.println( "destroy ...");
    }
}

