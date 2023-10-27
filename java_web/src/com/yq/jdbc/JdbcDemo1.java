package com.yq.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * 增加一条数据
 */
public class JdbcDemo1 {
    public static void main(String[] args) {
        Connection conn=null;
        Statement state=null;
        try {
            Class.forName("com.mysql.jdbc.Driver");
            conn =DriverManager.getConnection("jdbc:mysql://localhost:3306/db1","root","021028bx");
            String sql="insert into transfer_accs values(4,'xiaoming',3000)";
            state=conn.createStatement();
           int count= state.executeUpdate(sql);
            System.out.println("count");
           if(count==0){
               System.out.println("添加失败");
           }else{
               System.out.println("添加成功");
           }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }finally{
            if(state != null){
                try {
                    state.close();
                } catch (SQLException throwables) {
                    throwables.printStackTrace();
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
}
