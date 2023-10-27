package com.yq.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * 删除一条数据
 */
public class JdbcDemo3 {
    public static void main(String[] args) {
        Connection conn=null;
        Statement state=null;
        try {
            Class.forName("com.mysql.jdbc.Driver");
             conn= DriverManager.getConnection("jdbc:mysql://localhost:3306/db1","root","021028bx");
            String sql="delete from transfer_accs where id=3";
             state =conn.createStatement();
             int count=state.executeUpdate(sql);
            System.out.println(count);
            if(count==0){
                System.out.println("删除失败");
            }else{
                System.out.println("删除成功");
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
