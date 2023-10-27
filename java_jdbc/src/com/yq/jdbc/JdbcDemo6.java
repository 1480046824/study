package com.yq.jdbc;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * 简化jdbc操作
 * （1）把加载驱动和获取数据库连接对象简化
 * （2）把资源释放简化
 */
public class JdbcDemo6 {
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
           // Class.forName("com.mysql.jdbc.Driver");
            //conn = DriverManager.getConnection("jdbc:mysql:///db1", "root", "021028bx");
            conn=JdbcUtils.GetConnection();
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
        }finally{
            JdbcUtils.GetClose(rs,state,conn);
        }


        return emps;
    }
}
