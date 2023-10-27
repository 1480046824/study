package com.yq.mybatis;

import com.yq.mapper.UserMapper;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

/**
 * 使用Mapper代理
 * 使用包搜索来简化mybatis核心配置文件中的sql映射语句(<mapper></mapper>)
 *  使用<typeAliases></typeAliases>标记来简化填写sql语句返回结果（resultType）的全域名
 */
public class MybatisDemo2 {
    public static void main(String[] args) throws IOException {
        //从 XML 中构建 SqlSessionFactory
        String resource = "mybatis-config.xml";
        InputStream inputStream = Resources.getResourceAsStream(resource);
        SqlSessionFactory sfty = new SqlSessionFactoryBuilder().build(inputStream);
        //创建SqlSession对象
        SqlSession sqlSession = sfty.openSession();
        //注册Mapper代理对象
        UserMapper usermapper = sqlSession.getMapper(UserMapper.class);
        List<User> user = usermapper.selectAll();



    }

}
