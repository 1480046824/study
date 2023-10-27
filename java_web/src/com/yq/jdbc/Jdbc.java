package com.yq.jdbc;

import java.sql.*;

public class Jdbc {
    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        Class.forName("com.mysql.jdbc.Driver");
        Connection conn =DriverManager.getConnection("jdbc:mysql://localhost:3306/db1","root","021028bx");
        String sql = "update transfer_accs set balance=2000 where id=1";
        Statement statement =conn.createStatement();
        int execU=statement.executeUpdate(sql);
        System.out.println(execU);
        conn.close();
        statement.close();

    }
}
