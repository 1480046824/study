package com.yq.pd.tools.xss.filter;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

/**
 *  过滤器：过滤所有提交到服务器的请求参数
 */
public class XssFilter implements Filter {
    //
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        filterChain.doFilter(new XssRequestWrapper(request),servletResponse);
    }
}
