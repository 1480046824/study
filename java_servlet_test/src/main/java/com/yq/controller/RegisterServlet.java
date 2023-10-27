package com.yq.controller;

import com.yq.pojo.User;
import com.yq.service.UserService;
import org.springframework.stereotype.Service;

import javax.servlet.ServletException;
import javax.servlet.ServletInputStream;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/registerServlet")
public class RegisterServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
       /* *//*String requestURI = request.getRequestURI();
        System.out.println(requestURI);
        String method = request.getMethod();
        System.out.println(method);
        String header = request.getHeader("Cache-Control");
        System.out.println(header);
        BufferedReader reader = request.getReader();
        System.out.println(reader);
*//*
        response.setStatus(200);
        response.setHeader("woshidashuaige","liboxing");
        PrintWriter writer = response.getWriter();
        writer.write("welcome...");

*/
        //------------------------------------------------------------------------------------
        /*request.setCharacterEncoding("utf-8");*/
        String username = request.getParameter("username");
        Integer password = Integer.parseInt(request.getParameter("password"));
        username = new String(username.getBytes("ISO-8859-1"), "UTF-8");
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        System.out.println(user);
        UserService userService = new UserService();
        boolean result = userService.addUserService(user);
        if(result==true){
            //注册成功
           /* request.getRequestDispatcher("/loginServlet").forward(request,response);*/
            Cookie cookie = new Cookie("user",username);
            response.addCookie(cookie);
            HttpSession session = request.getSession();
            session.setAttribute("user",user);
            response.sendRedirect("/java_servlet_test/login.jsp");
        }else{
            //注册失败

        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        this.doPost(req,resp);
    }
}
