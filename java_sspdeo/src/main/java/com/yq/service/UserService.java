package com.yq.service;

import com.yq.mapper.BrandMapper;
import com.yq.mapper.UserMapper;
import com.yq.pojo.Brand;
import com.yq.pojo.User;
import com.yq.utils.SqlSessionFactoryUtils;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import java.util.List;

public class UserService {
    //获取sqlSessionFactory对象
    private SqlSessionFactory sqlSessionFactory = SqlSessionFactoryUtils.getsqlSessionFactory();
    /**
     * 登录
     */
    public User loginService(String username,Integer password){
        SqlSession sqlSession = sqlSessionFactory.openSession();
        //获取Mapper代理
        UserMapper mapper = sqlSession.getMapper(UserMapper.class);
        //执行方法
        User user = mapper.login(username, password);
        //释放资源
        sqlSession.close();
        return user;
    }
    /**
     * 注册
     */
    public boolean registerService(User user){
        //获取sqlSession对象
        SqlSession sqlSession = sqlSessionFactory.openSession();
        //获取Mapper代理
        UserMapper mapper = sqlSession.getMapper(UserMapper.class);
        //执行selectById
        User result = mapper.selectById(user);
        //判断result是否为null
        if(result==null){
            //添加用户
            mapper.add(user);
            sqlSession.commit();
        }
        //清理资源
        sqlSession.close();
        return result==null;
    }
}
