package com.yq.jdbc;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

/**
 * 用户登录
 * 通过控制台输入user password
 * 判断是否能成功登录
 */
public class JdbcDemo7 {
    public static void main(String[] args) {
        System.out.println("输入用户名");
        Scanner scanner = new Scanner(System.in);
        String user = scanner.nextLine();
        System.out.println("请输入密码");
        String password = scanner.nextLine();
        JdbcDemo7 jd = new JdbcDemo7();
        boolean flag = jd.Prepares(user, password);
        if(flag==true){
            System.out.println("登录成功");
        }else{
            System.out.println("用户名或密码错误");
        }
    }

    public boolean Prepares(String user,String password){
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        boolean next=false;
        try {
            conn = JdbcUtils.GetConnection();
            String sql = "SELECT * FROM USER WHERE USER=? AND PASSWORD=?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, user);
            pstmt.setString(2, password);
            rs = pstmt.executeQuery();
           next = rs.next();
        } catch (SQLException throwables) {
            throwables.printStackTrace();
        }
        JdbcUtils.GetClose(rs, pstmt, conn);
      return next;
    }

}