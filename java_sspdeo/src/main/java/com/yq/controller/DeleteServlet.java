package com.yq.controller;

import com.yq.service.BrandService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/deleteServlet")
public class DeleteServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //获取id
        Integer id = Integer.parseInt(request.getParameter("id"));
        //把id传给BrandService
        BrandService brandService = new BrandService();
        brandService.deleteBrand(id);
        //请求转发到SelectAllServlet
        request.getRequestDispatcher("/selectAllServlet").forward(request,response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
this.doPost(request,response);
    }
}
