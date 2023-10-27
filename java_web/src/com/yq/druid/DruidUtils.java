package com.yq.druid;

import com.alibaba.druid.pool.DruidDataSourceFactory;
import org.w3c.dom.ls.LSOutput;

import javax.sql.DataSource;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;

public class DruidUtils {
  private static  DataSource dataSource;

    public static Connection getConnection1() throws SQLException {
    return dataSource.getConnection();
}
    static {
        try {
            Properties pro = new Properties();
            ClassLoader cls = DruidUtils.class.getClassLoader();
            InputStream is = cls.getResourceAsStream("druid.properties");
            pro.load(is);
            dataSource = DruidDataSourceFactory.createDataSource(pro);
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

public static void getClose(ResultSet rs, PreparedStatement pstmt,Connection conn){
 if(rs!=null){
     try {
         rs.close();
     } catch (SQLException throwables) {
         throwables.printStackTrace();
     }
 }
 if(pstmt!=null){
     try {
         pstmt.close();
     } catch (SQLException throwables) {
         throwables.printStackTrace();
     }
 }
if(conn!=null){
    try {
        conn.close();
    } catch (SQLException throwables) {
        throwables.printStackTrace();
    }
}
}
}
