package com.yq.controller;

import com.yq.pojo.User;
import com.yq.service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/registerServlet")
public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //获取数据username,password,checkCode
        String username = request.getParameter("username");
        Integer password = Integer.parseInt(request.getParameter("password"));
        String checkCode = request.getParameter("checkCode");
        //把数据封装到user中
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        //判断验证码是否正确
        HttpSession session = request.getSession();
        String checkCode1 = (String) session.getAttribute("outputVerifyImage");
        System.out.println(checkCode1);
      if(!checkCode1.equals(checkCode)){
          session.setAttribute("register_msg","验证码错误");
          response.sendRedirect("/java_sspdeo/register.jsp");
          return ;
      }
        //把user传给UserService
        UserService userService = new UserService();
        boolean result = userService.registerService(user);
        if(result == true){
            //注册成功
             session = request.getSession();
            session.setAttribute("register_msg","注册成功，请登录");
            response.sendRedirect("/java_sspdeo/login.jsp");
        }else{
            //注册失败
            request.setAttribute("register_msg","用户名已存在");
            request.getRequestDispatcher("/register.jsp").forward(request,response);
        }

    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
this.doPost(request,response);
    }
}
