package com.yq.luckdraw.commons;


import com.yq.luckdraw.pojo.UserAuth;
import com.yq.luckdraw.service.UserAuthService;
import com.yq.luckdraw.service.impl.UserServiceImpl;
import com.yq.luckdraw.utils.AutoLogout;
import com.yq.luckdraw.utils.exception.UnauthorizedException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.ArrayList;

/**
 * 拦截器
 */
@Component
public class ProjectInterceptor implements HandlerInterceptor {

    @Autowired
    private UserAuthService userAuthService;

    //在执行方法前拦截
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        if (handler instanceof HandlerMethod) {
            //准备相关参数
            HandlerMethod h = (HandlerMethod) handler;
            String userAccount = request.getHeader("Access-Token");
            //获取方法名
            String methodName = h.getMethod().getName();

            //记录用户操作
            AutoLogout.userPerformedOperation(userAccount);


            //权限校验
            //判断是否添加@RequirePermission注解
            RequirePermission annotation = h.getMethodAnnotation(RequirePermission.class);
            if (annotation != null) {
                System.out.println("用户想执行的操作是:" + h.getMethodAnnotation(RequirePermission.class).value());
                // 获取注解中的权限信息
                long[] authIds = annotation.value();
                ArrayList<UserAuth> userAuths = new ArrayList<>();
                for (long authId : authIds) {
                    userAuths.add(new UserAuth(null, userAccount, authId, 0L));
                }
                // 进行权限校验
                boolean hasPermission = userAuthService.checkAuth(userAuths);
                if (!hasPermission) {
                    // 没有权限，返回错误响应或执行其他处理
                    throw new UnauthorizedException("用户权限不足");
                }
            }
        }
        return true;
    }

    //执行方法后拦截
    @Override
    public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler, ModelAndView modelAndView) throws Exception {

    }

    //执行完拦截
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) throws Exception {

    }
}
