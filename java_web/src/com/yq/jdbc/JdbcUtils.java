package com.yq.jdbc;

import java.io.IOException;
import java.io.InputStream;
import java.sql.*;
import java.util.Properties;

import static java.lang.Class.forName;

/**
 * 简化jdbc
 */
public class JdbcUtils {
    private static String name;
    private static String driver;
    private static String url;
    private static String password;



    public static Connection GetConnection() throws SQLException {
        return DriverManager.getConnection(url,name,password);
    }
    static{
        //简化数据库连接对象和加载驱动
        Properties pro = new Properties();
        ClassLoader clr = JdbcUtils.class.getClassLoader();
        InputStream res = clr.getResourceAsStream("jdbc.properties");
        try {
            pro.load(res);
            driver = pro.getProperty("driver");
            name = pro.getProperty("name");
            url = pro.getProperty("url");
            password = pro.getProperty("password");
            Class.forName(driver);
        } catch (IOException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }

    }
   public static void GetClose(ResultSet rs, Statement state,Connection conn){
       if(rs!=null){
           try {
               rs.close();
           } catch (SQLException throwables) {
               throwables.printStackTrace();
           }
       }
       if(state!=null){
           try {
               state.close();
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
   public static void GetClose(Statement state,Connection conn){
        if(state!=null){
            try {
                state.close();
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


