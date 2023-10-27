package com.yq.web;

import com.yq.mapper.UserMapper;
import com.yq.utils.SqlSessionFactoryUtils;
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

@WebServlet("/register")
public class Response extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //获取username和password
        Integer password = Integer.parseInt(request.getParameter("password"));
        String username1 = request.getParameter("username");
        String username = new String(username1.getBytes("ISO-8859-1"), "UTF-8");
        //创建SqlSessionFactory对象
        //创建SqlSession对象
        SqlSession sqlSession =   SqlSessionFactoryUtils.getSqlSessionFactory().openSession();
        //创建Mapper代理
        UserMapper mapper = sqlSession.getMapper(UserMapper.class);
        //执行方法
        int result = mapper.insert(username,password);
        sqlSession.commit();
        //判断是否注册成功
        response.setContentType("text/html;charset=utf-8");
        PrintWriter writer = response.getWriter();
        if(result==0){
      writer.write("<h1>注册失败</h1>");
        }else{
            writer.write("<h1>注册成功</h1>");
        }
        //释放资源
        sqlSession.close();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request,response);
    }
}
