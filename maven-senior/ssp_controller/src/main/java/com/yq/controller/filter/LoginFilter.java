package com.yq.controller.filter;



import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;
import java.io.IOException;

@WebFilter("/*")
public class LoginFilter implements Filter {
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws ServletException, IOException {
       HttpServletRequest req= (HttpServletRequest) request;
       //判断与登录、注册相关的页面放行
        String[] uri={"/login.jsp","/css/","/imgs/","loginServlet","/register.jsp","/registerServlet","checkCodeServlet"};
        String URL = req.getRequestURL().toString();
        System.out.println(URL);
        for (String u : uri) {
            if(URL.contains(u)){
                chain.doFilter(request,response);
                return;
            }
        }
        //判断是否登录
        HttpSession session = req.getSession();
        Object user = session.getAttribute("user");
        if(user!=null){
            //已经登录了，放行
            chain.doFilter(request, response);
        }else{
            //还没登录，跳转到登录页面
            session.setAttribute("login_msg","你还没有登录");
            req.getRequestDispatcher("/login.jsp").forward(request,response);
        }

    }
    public void destroy() {
    }
    public void init(FilterConfig config) throws ServletException {

    }

}
