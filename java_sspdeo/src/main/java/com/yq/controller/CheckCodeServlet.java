package com.yq.controller;

import com.yq.utils.CheckCodeUtil;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebServlet("/checkCodeServlet")
public class CheckCodeServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //生成验证码图片
        ServletOutputStream os = response.getOutputStream();
        String outputVerifyImage = CheckCodeUtil.outputVerifyImage(100, 50, os, 4);
        //把数据存入session域中
        HttpSession session = request.getSession();
        session.setAttribute("outputVerifyImage",outputVerifyImage);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
this.doPost(request,response);
    }
}
