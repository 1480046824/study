package com.yq.controller;

import com.yq.pojo.Brand;
import com.yq.service.BrandService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet( "/modifyServlet")
public class modifServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //接受数据
        String id = request.getParameter("id");
        String brandName1 = request.getParameter("brandName");
        Integer ordered = Integer.parseInt(request.getParameter("ordered"));
        String description1 = request.getParameter("description");
        String status = request.getParameter("status");
        String brandName = new String(brandName1.getBytes("iso-8859-1"), "utf-8");
        String description = new String(description1.getBytes("ISO-8859-1"), "utf-8");
        //封装数据并把brand传给BrandService
        Brand brand = new Brand();
        brand.setId(Integer.parseInt(id));
        brand.setBrandName(brandName);
        brand.setOrdered(ordered);
        brand.setDescription(description);
        brand.setStatus(Integer.parseInt(status));
        BrandService brandService = new BrandService();
        brandService.modifyBrand(brand);
        //请求转发到SelectAllServlet
        request.getRequestDispatcher("/selectAllServlet").forward(request,response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
this.doPost(request,response);
    }
}
