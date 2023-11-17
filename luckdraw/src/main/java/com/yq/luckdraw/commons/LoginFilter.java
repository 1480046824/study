package com.yq.luckdraw.commons;


import com.alibaba.fastjson.JSON;
import com.yq.luckdraw.utils.Result;
import com.yq.luckdraw.utils.UserSession;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.AntPathMatcher;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 登录拦截器
 */
@WebFilter(value = "/*" )
@Slf4j
public class LoginFilter implements Filter {

    // 路径匹配器：支持通配符
    private static final AntPathMatcher PATH_MATCHER = new AntPathMatcher();

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain)
            throws IOException, ServletException {
        // 获取本次请求的uri判断是否放行
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        //放行所有OPTIONS请求
        log.info("拦截到请求: {}", request.getRequestURI());
        //拦截器取到请求先进行判断，如果是OPTIONS请求，则放行
        if("OPTIONS".equals(request.getMethod().toUpperCase())) {
            filterChain.doFilter(request, response);
            log.info("放行请求： {}", request.getRequestURI());
            return;
        }
        //设置放行的资源
        String[] uris = new String[] {"/static/**","/backend/**","/user/register","/user/login","/user/sendMsg/","/prize/**","/media/**"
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
        Object employee = UserSession.getAttribute(request.getHeader("Access-Token"));
        // （1）判断员工是否已经登录，如果没有登录则跳回登录界面
        if (employee != null && employee != "" ) {
            // 已经登录
            filterChain.doFilter(servletRequest, servletResponse);
            return;
        }else {
            // 还没登录，跳回登录页面

            //设置跨域访问
            //允许跨域的主机地址
            response.setHeader("Access-Control-Allow-Origin", "*");
            //允许跨域的请求方法GET, POST, HEAD 等
            response.setHeader("Access-Control-Allow-Methods", "*");
            //重新预检验跨域的缓存时间 (s)
            response.setHeader("Access-Control-Max-Age", "4200");
            //允许跨域的请求头
            response.setHeader("Access-Control-Allow-Headers", "*");
            //是否携带cookie
            response.setHeader("Access-Control-Allow-Credentials", "true");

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
