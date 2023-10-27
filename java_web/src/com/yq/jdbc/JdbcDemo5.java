package com.yq.jdbc;

import jdk.nashorn.internal.objects.NativeError;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * 查询一个表，并把查询到的结果封装集合
 */

public class JdbcDemo5 {
    public static void main(String[] args) {
        List<Emp> allfinsh = new JdbcDemo5().Allfinsh();
        for(Object obj:allfinsh){
            System.out.println(obj);
        }
    }
     public List<Emp> Allfinsh(){
         List<Emp> emps= new ArrayList<Emp>();
         ResultSet rs=null;
         Statement state=null;
         Connection conn=null;
         try {
             Class.forName("com.mysql.jdbc.Driver");
             conn = DriverManager.getConnection("jdbc:mysql:///db1", "root", "021028bx");
             String sql="select * from emp";
             state = conn.createStatement();
              rs = state.executeQuery(sql);
              Emp emp=null;
             while(rs.next()){
                 int id = rs.getInt("id");
                 String name = rs.getString("name");
                 double math = rs.getDouble("math");
                 int age = rs.getInt("age");
                 double english = rs.getDouble("english");
                 double chinese = rs.getDouble("chinese");
                 emp=new Emp();
                 emp.setId(id);
                 emp.setAge(age);
                 emp.setChinese(chinese);
                 emp.setEnglish(english);
                 emp.setMath(math);
                 emp.setName(name);
                 emps.add(emp);
             }
         } catch (SQLException throwables) {
             throwables.printStackTrace();
         } catch (ClassNotFoundException e) {
             e.printStackTrace();
         } finally{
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

         return emps;
     }
}

