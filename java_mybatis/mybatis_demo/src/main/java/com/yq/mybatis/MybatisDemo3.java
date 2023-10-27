package com.yq.mybatis;

import com.yq.mapper.BrandMapper;
import com.yq.mapper.UserMapper;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;
import org.w3c.dom.ls.LSOutput;

import java.io.IOException;
import java.io.InputStream;
import java.util.*;

public class MybatisDemo3 {
    Brand brand = new Brand();

    public static void main(String[] args) throws IOException {
        MybatisDemo3 mybatisDemo3 = new MybatisDemo3();
        // mybatisDemo3.selsectAll();
        // mybatisDemo3.selectId();
        //mybatisDemo3.selectByCondition();
        //mybatisDemo3.add();
        // mybatisDemo3.update();
       // mybatisDemo3.delete();
       mybatisDemo3.deletes();
    }

    /**
     * 查询所有
     */
    public void selsectAll() throws IOException {
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sfty = new SqlSessionFactoryBuilder().build(inputStream);
        //创建SqlSession对象
        SqlSession sqlSession = sfty.openSession();
        //注册Mapper代理对象
        BrandMapper brandmapper = sqlSession.getMapper(BrandMapper.class);
        //执行sql
        List<Brand> listbrands = brandmapper.selectAll();
        System.out.println(listbrands);
        //清理资源
        sqlSession.close();
    }

    /**
     * 根据id查数据
     */
    public void selectId() throws IOException {
        int id = 1;
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sfty = new SqlSessionFactoryBuilder().build(inputStream);
        //创建SqlSession对象
        SqlSession sqlSession = sfty.openSession();
        //注册Mapper代理对象
        BrandMapper brandmapper = sqlSession.getMapper(BrandMapper.class);
        //执行sql
        Brand brands = brandmapper.selectId(id);
        System.out.println(brands);
        //清理资源
        sqlSession.close();
    }

    /**
     * 多条件查询
     */
    public void selectByCondition() throws IOException {
        Integer status = 1;
        String description = "小米";
        String brandName = "小米";
        description = "%" + description + "%";
        brandName = "%" + brandName + "%";
        //brand.setBrandName(brandName);
        brand.setDescription(description);
        // brand.setStatus(status);
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sfty = new SqlSessionFactoryBuilder().build(inputStream);
        //创建SqlSession对象
        SqlSession sqlSession = sfty.openSession();
        //注册Mapper代理对象
        BrandMapper brandmapper = sqlSession.getMapper(BrandMapper.class);
        //执行sql
        List<Brand> listbrands2 = brandmapper.selectByCondition(brand);
        System.out.println(listbrands2);
        //清理资源
        sqlSession.close();
    }

    /**
     * 添加
     */
    public void add() throws IOException {
        String brandName = "松鼠";
        Integer ordered = 100;
        String description = "松鼠有限责任公式";
        Integer status = 1;
        Map map = new HashMap();
        map.put("brandName", brandName);
        map.put("ordered", ordered);
        map.put("description", description);
        map.put("status", status);
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sfty = new SqlSessionFactoryBuilder().build(inputStream);
        //创建SqlSession对象
        SqlSession sqlSession = sfty.openSession();
        //注册Mapper代理对象
        BrandMapper brandmapper = sqlSession.getMapper(BrandMapper.class);
        //执行sql
        int count = brandmapper.add(map);
        System.out.println(count);
        //提交事务
        sqlSession.commit();
        //清理资源
        sqlSession.close();

    }

    /**
     * 修改
     */
    public void update() throws IOException {
        String brandName = "";
        Integer ordered = 1000000;
        String description = "zhen光限责任公式";
        Integer status = 1;
        Integer id = 8;
        Map map = new HashMap();
        // map.put("brandName",brandName);
        map.put("ordered", ordered);
        map.put("description", description);
        //map.put("status",status);
        map.put("id", id);
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sfty = new SqlSessionFactoryBuilder().build(inputStream);
        //创建SqlSession对象
        SqlSession sqlSession = sfty.openSession();
        //注册Mapper代理对象
        BrandMapper brandmapper = sqlSession.getMapper(BrandMapper.class);
        //执行sql
        brandmapper.update(map);
        //提交事务
        sqlSession.commit();
        //清理资源
        sqlSession.close();
    }

    /**
     * 删除
     */
    public void delete() throws IOException {
        Integer id = 7;
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sfty = new SqlSessionFactoryBuilder().build(inputStream);
        //创建SqlSession对象
        SqlSession sqlSession = sfty.openSession();
        //注册Mapper代理对象
        BrandMapper brandmapper = sqlSession.getMapper(BrandMapper.class);
        //执行sql
        brandmapper.delete(id);
        //提交事务
        sqlSession.commit();
        //清理资源
        sqlSession.close();
    }

    public void deletes() throws IOException {
        Integer[] ids={16,17};
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sfty = new SqlSessionFactoryBuilder().build(inputStream);
        //创建SqlSession对象
        SqlSession sqlSession = sfty.openSession();
        //注册Mapper代理对象
        BrandMapper brandmapper = sqlSession.getMapper(BrandMapper.class);
        //执行sql
        brandmapper.deletes(ids);
        //提交事务
        sqlSession.commit();
        //清理资源
        sqlSession.close();
    }
}
