package com.yq.controller;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;


import java.io.IOException;
@WebFilter("/a.jsp")
public class FilterDemo implements Filter {
    public void init(FilterConfig filterConfig) throws ServletException {

    }

    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        System.out.println("1FilterDemo...");
        //放行
        filterChain.doFilter(servletRequest,servletResponse);
        System.out.println("4FilterDemo。。。");
    }

    public void destroy() {

    }
}
