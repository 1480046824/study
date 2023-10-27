package com.yq.controller;

import com.yq.pojo.User;
import com.yq.service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet( "/loginServlet")
public class LoginServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //获取username，password，remember
        String username = request.getParameter("username");
        String password1 = request.getParameter("password");
        Integer password = Integer.parseInt(password1);
        String remember = request.getParameter("remember");
        username= new String(username.getBytes("iso-8859-1"), "utf-8");
        //把username，password传给UserService并接受brand
        UserService userService = new UserService();
        User user = userService.loginService(username, password);
        //判断是否登录成功
        if(user!=null){
            //登录成功，跳转到主页面
              //判断是否勾选记住复选框
            if("1".equals(remember)){
                //把数据存入cookie
                Cookie c_username = new Cookie("username",username);
                Cookie c_password = new Cookie("password", password1);
                c_username.setMaxAge(60*60*24*7);
                c_password.setMaxAge(60*60*24*7);
                response.addCookie(c_password);
                response.addCookie(c_username);
            }
              //把user存入Session域中
            HttpSession session = request.getSession();
            session.setAttribute("user",user);
            //重定向
            response.sendRedirect("/java_sspdeo/brand.jsp");
        }else{
            //显示用户名或密码错误
            request.setAttribute("login_msg","用户名或密码错误");
            //请求转发
            request.getRequestDispatcher("/login.jsp").forward(request,response);
        }
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
      this.doPost(request,response);
    }
}
