package com.yq.controller;

import com.yq.pojo.Brand;
import com.yq.service.BrandService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet( "/selectAllServlet")
public class SelectAllServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //获取brands
        BrandService brandService = new BrandService();
        List<Brand> brands = brandService.getBrands();
        //把brands存放到request域中
        request.setAttribute("brands",brands);
        //请求转发
        request.getRequestDispatcher("/brand.jsp").forward(request,response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
this.doPost(request,response);
    }
}
