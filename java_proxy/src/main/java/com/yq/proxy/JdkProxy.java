package com.yq.proxy;


import com.yq.dao.UserMapper;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/**
 * jdk动态代理：代理对象
 */
public class JdkProxy {
  private Object userMapper;
    public JdkProxy(Object userMapper) {
        this.userMapper = userMapper;
    }

    //创建动态代理对象
/* .newProxyInstance(ClassLoader loader, Class<?>[] interfaces,reflect.InvocationHandler h)
    ClassLoader loader,   --被代理对象的类加载器
    Class<?>[] interfaces,   --被代理对象接口类型
    @NotNull reflect.InvocationHandler h   --代理对象核心执行方法
*/
    public  Object getProxyInstance(){
        return  Proxy.newProxyInstance(userMapper.getClass().getClassLoader(),userMapper.getClass().getInterfaces(), new InvocationHandler() {
            public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                //增强
                long start = System.currentTimeMillis();
                //被代理对象所要执行的方法
                Object invoke =  method.invoke(userMapper,args);
                //增强
                long destroy = System.currentTimeMillis();
                System.out.println("执行时间为： "+(destroy-start)+"ms");
                return invoke;
            }
        });
    }

}
