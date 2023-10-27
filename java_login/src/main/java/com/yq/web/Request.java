package com.yq.web;

import com.yq.mapper.UserMapper;
import com.yq.pojo.User;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintWriter;

@WebServlet("/logindemo")
public class Request extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //获取请求体中的password，username
        request.setCharacterEncoding("UTF-8");
        String username = request.getParameter("username");
        Integer password = Integer.parseInt(request.getParameter("password"));
        //创建SqlSessionFactory对象
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sqlSessionFactory = new SqlSessionFactoryBuilder().build(inputStream);
        //创建sqlSession对象
        SqlSession sqlSession = sqlSessionFactory.openSession();
        //创建Mapper代理
        UserMapper mapper = sqlSession.getMapper(UserMapper.class);
        //执行方法
        User result = mapper.select(username, password);
        //判断查寻到User对象是否为null，为null返回登陆失败；不为null则登陆成功
        response.setContentType("text/html;charset=utf-8");
        if(result!=null){
            PrintWriter writer = response.getWriter();
            writer.write("<h1 >登录成功</h1> ");
        }else{
            PrintWriter writer = response.getWriter();
            writer.write("<h1>登录失败</h1>");
        }
        //释放资源
        sqlSession.close();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request,response);
    }
}
