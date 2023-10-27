package com.yq.service;


import com.yq.mapper.BrandMapper;
import com.yq.pojo.Brand;
import com.yq.utils.SqlSessionFactoryUtils;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import java.util.List;

public class BrandService {
    //获取sqlSessionFactory对象
        private  SqlSessionFactory sqlSessionFactory = SqlSessionFactoryUtils.getsqlSessionFactory();
    public List<Brand> getBrands() {
        //获取sqlSession
        SqlSession sqlSession = sqlSessionFactory.openSession();
        //获取Mapper代理
        BrandMapper mapper = sqlSession.getMapper(BrandMapper.class);
        //执行方法
        List<Brand> brands = mapper.selectAll();
        //释放资源
        sqlSession.close();
        return brands;
    }
    public void AddBrand(Brand brand){
        //获取sqlSession
        SqlSession sqlSession = sqlSessionFactory.openSession();
        //获取Mapper代理
        BrandMapper mapper = sqlSession.getMapper(BrandMapper.class);
        //执行方法
        mapper.add(brand);
        //提交事务
        sqlSession.commit();
        //释放资源
        sqlSession.close();
    }
    public Brand selectById(Integer id){
        //获取sqlSession
        SqlSession sqlSession = sqlSessionFactory.openSession();
        //获取Mapper代理
        BrandMapper mapper = sqlSession.getMapper(BrandMapper.class);
        //执行方法
        Brand brand = mapper.selectById(id);
        //提交事务
        sqlSession.commit();
        //释放资源
        sqlSession.close();
        return brand ;
    }
    public void modifyBrand(Brand brand){
        //获取sqlSession
        SqlSession sqlSession = sqlSessionFactory.openSession();
        //获取Mapper代理
        BrandMapper mapper = sqlSession.getMapper(BrandMapper.class);
        //执行方法
       mapper.modify(brand);
        //提交事务
        sqlSession.commit();
        //释放资源
        sqlSession.close();
    }
    public void deleteBrand(Integer id){
        //获取sqlSession
        SqlSession sqlSession = sqlSessionFactory.openSession();
        //获取Mapper代理
        BrandMapper mapper = sqlSession.getMapper(BrandMapper.class);
        //执行方法
       mapper.delete(id);
        //提交事务
        sqlSession.commit();
        //释放资源
        sqlSession.close();
    }

}