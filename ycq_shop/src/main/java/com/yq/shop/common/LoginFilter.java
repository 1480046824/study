package com.yq.shop.common;

import com.alibaba.fastjson.JSON;
import com.yq.shop.controller.UserController;
import com.yq.shop.utils.Result;
import com.yq.shop.utils.UserIdSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.AntPathMatcher;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 登录拦截器
 */
//@WebFilter(value = "/*" )
public class LoginFilter implements Filter {
    // 日志对象
    private final static Logger log = LoggerFactory.getLogger(UserController.class);

    // 路径匹配器：支持通配符
    private static final AntPathMatcher PATH_MATCHER = new AntPathMatcher();

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain)
            throws IOException, ServletException {
        // 获取本次请求的uri判断是否放行
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;

        log.info("拦截到请求: {}", request.getRequestURI());
        // 设置放行的资源
        String[] uris = new String[] {"/user/register","/user/login","/user/sendMsg/"
        };
        for (String uri : uris) {
            // 如果本次请求的URI和uri一样则放行
            if (PATH_MATCHER.match(uri, request.getRequestURI())) {
                filterChain.doFilter(request, response);
                log.info("放行请求： {}", request.getRequestURI());
                return;
            }
        }
        //获取请求头中的参数
        Object employee = UserIdSession.getAttribute( request.getHeader("Access-Token"));
        // （1）判断员工是否已经登录，如果没有登录则跳回登录界面
        if (employee != null && employee != "" ) {
            // 已经登录
            filterChain.doFilter(servletRequest, servletResponse);
            return;
        }else {
            // 还没登录，跳回登录页面
            response.getWriter().write(JSON.toJSONString(Result.fail("NOTLOGIN")));
        }
    }
/*
    private String extractJsonData(HttpServletRequest request) throws IOException {
        // 从请求体中读取 JSON 数据
        StringBuilder requestBody = new StringBuilder();

        BufferedReader reader = request.getReader();
        String line;
        while ((line = reader.readLine()) != null) {


            requestBody.append(line);
        }

        reader.close();

        return requestBody.toString();
    }
*/

}
