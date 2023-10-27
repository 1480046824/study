package com.yq.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *创建一个表
 */
public class JdbcDemo4 {
    public static void main(String[] args) {
        Statement state=null;
        Connection conn=null;
        try {
            Class.forName("com.mysql.jdbc.Driver");
            conn= DriverManager.getConnection("jdbc:mysql:///db1","root","021028bx");
            String sql="create table emps1( id int, name varchar(20))";
           state=conn.createStatement();
           int count= state.executeUpdate(sql);
            System.out.println(count);
            if(count==0){
                System.out.println("创建成功");
            }else{
                System.out.println("创建失败");
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }finally{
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
}
