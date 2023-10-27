package com.yq.controller;

import com.yq.pojo.User;
import com.yq.service.SelectByNameService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/selectByNameServlet")
public class SelectByNameServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //获取username
        String username = request.getParameter("username");
        username = new String(username.getBytes("iso-8859-1"), "utf-8");
        //把username传给SelectByNameService
        SelectByNameService selectByNameService = new SelectByNameService();
        User user = selectByNameService.selectByNameService(username);
        //判断
        if(user==null){
            //用户名不存在
            response.getWriter().write("true");
        }else{
            //用户名存在
            response.getWriter().write("false");
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
this.doPost(request,response);
    }
}
