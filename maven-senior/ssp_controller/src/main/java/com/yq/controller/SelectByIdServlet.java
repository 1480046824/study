package com.yq.controller;

import com.yq.pojo.Brand;
import com.yq.service.BrandService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/selectByIdServlet")
public class SelectByIdServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //获取id
        Integer id = Integer.parseInt(request.getParameter("id"));
        //把id传给BrandService,并获取brand
        BrandService brandService = new BrandService();
        Brand brand = brandService.selectById(id);
        //把brand放入request域中
        request.setAttribute("brand",brand);
        //请求转发
        request.getRequestDispatcher("/modifBrand.jsp").forward(request,response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
this.doPost(request,response);
    }
}
