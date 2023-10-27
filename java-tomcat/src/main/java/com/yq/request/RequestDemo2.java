package com.yq.request;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Map;
import java.util.Set;

/**
 * 通用型获取参数
 */
@WebServlet("/reqdemo2")
public class RequestDemo2 extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
       //获取所有参数
        Map<String, String[]> maps= req.getParameterMap();
        Set<String> strings = maps.keySet();
        for (String string : strings) {
            System.out.print(string + ":");
            String[] strings1 = maps.get(string);
            for (String s :strings1){
                System.out.print(s+" ");
            }
            System.out.println("");
        }
        System.out.println("------------------------------");
        //通过key 获取value数组
        String[] habits1 = req.getParameterValues("habits");
        for (String habit : habits1) {
            System.out.println(habit);
        }
        //通过key 获取单个value
        String username = req.getParameter("username");
        System.out.println(username);
        String password = req.getParameter("password");
        System.out.println(password);

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doGet(req,resp);
    }
}
