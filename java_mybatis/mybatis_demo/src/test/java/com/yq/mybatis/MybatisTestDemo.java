package com.yq.mybatis;

import com.yq.mapper.UserMapper;
import org.apache.ibatis.annotations.ResultType;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.junit.Test;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;

/**
 * 使用注解进行查询，增，删，改
 */
public class MybatisTestDemo {
    /**
     * 查询
     */
    @Test
    public void selectupTest() throws IOException {
        //从 XML 中构建 SqlSessionFactory
        Integer id=1;
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sfty = new SqlSessionFactoryBuilder().build(inputStream);
        //创建SqlSession对象
        SqlSession sqlSession = sfty.openSession();
        //执行sql
        UserMapper mapper = sqlSession.getMapper(UserMapper.class);
        User selectup = mapper.selectup(id);
        System.out.println(selectup);

    }
    /**
     * 增
     */
    @Test
    public void UpdateTest() throws IOException {
        //从 XML 中构建 SqlSessionFactory
        String username="阿古多";
        String password="1433223";
        String gender="女";
        String addr="王者峡谷";
        Map map = new HashMap();
        map.put("username",username);
        map.put("password",password);
        map.put("gender",gender);
        map.put("addr",addr);
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sfty = new SqlSessionFactoryBuilder().build(inputStream);
        //创建SqlSession对象
        SqlSession sqlSession = sfty.openSession();
        //执行sql
        UserMapper mapper = sqlSession.getMapper(UserMapper.class);
       mapper.insertTest(map);
       //提交事务
        sqlSession.commit();
        //清理资源
        sqlSession.close();


    }
    /**
     * 删
     */
    @Test
    public void deleteTest() throws IOException {
        //从 XML 中构建 SqlSessionFactory
        Integer id=5;
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sfty = new SqlSessionFactoryBuilder().build(inputStream);
        //创建SqlSession对象
        SqlSession sqlSession = sfty.openSession();
        //执行sql
        UserMapper mapper = sqlSession.getMapper(UserMapper.class);
        mapper.deleteTest(id);
        //提交事务
        sqlSession.commit();
        //清理资源
        sqlSession.close();


    }

    /**
     * 批量删除
     * @throws IOException
     */
    @Test
    public void deletesTest() throws IOException {
        //从 XML 中构建 SqlSessionFactory
        int[] ids={6,7,8,9,10,11,12};
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sfty = new SqlSessionFactoryBuilder().build(inputStream);
        //创建SqlSession对象
        SqlSession sqlSession = sfty.openSession();
        //执行sql
        UserMapper mapper = sqlSession.getMapper(UserMapper.class);
        mapper.deletesTest(ids);
        //提交事务
        sqlSession.commit();
        //清理资源
        sqlSession.close();


    }
    /**
     * 改
     */
    @Test
    public void updateTest() throws IOException {
        //从 XML 中构建 SqlSessionFactory
       String password="6718";
       Integer id=13;
       Map map=new HashMap();
       map.put("id",id);
       map.put("password",password);
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sfty = new SqlSessionFactoryBuilder().build(inputStream);
        //创建SqlSession对象
        SqlSession sqlSession = sfty.openSession();
        //执行sql
        UserMapper mapper = sqlSession.getMapper(UserMapper.class);
        mapper.updateTest(map);
        //提交事务
        sqlSession.commit();
        //清理资源
        sqlSession.close();


        }
    }


