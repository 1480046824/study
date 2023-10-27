package test;

import com.yq.jdbc.Emp;
import org.junit.Test;
import test.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcDemoTest {
    /**
     * 增，删，查寻所有，根据name查寻
     */


    /**
     * 增
     */
    @Test
    public void add() throws Exception {
        Class.forName("com.mysql.jdbc.Driver");
        Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/db1", "root", "021028bx");
        String sql = "insert into emp values(null,'孙悟空',1888,33,33,33)";
        Statement statement = connection.createStatement();
        statement.executeUpdate(sql);
        statement.close();
        connection.close();

    }
    /**
     * 删
     */
    @Test
    public void delete() throws Exception {
        Class.forName("com.mysql.jdbc.Driver");
        Connection connection = DriverManager.getConnection("jdbc:mysql:///db1", "root", "021028bx");
        String sql="delete from emp where id=?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        preparedStatement.setInt(1,9);
        preparedStatement.executeUpdate();
        preparedStatement.close();
        connection.close();
    }

    /**
     * 根据name查寻
     */
    @Test
    public void selectByName() throws SQLException {
        Emp emp=null;
        Connection connection = JdbcUtils.getConnection();
        String sql="select * from emp where name=?";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);

        preparedStatement.setString(1,"孙悟空");
        ResultSet resultSet = preparedStatement.executeQuery();
       while(resultSet.next()){
           int id = resultSet.getInt("id");
           String name1 = resultSet.getString("name");
           int age = resultSet.getInt("age");
           int math = resultSet.getInt("math");
           int english = resultSet.getInt("english");
           int chinese = resultSet.getInt("chinese");
           emp = new Emp();
           emp.setId(id);
           emp.setName(name1);
           emp.setMath(math);
           emp.setEnglish(english);
           emp.setAge(age);
           System.out.println(emp);
       }
        JdbcUtils.getClose(connection,preparedStatement,resultSet);

    }
    /**
     * 查询所有
     */
    @Test
    public void selectAll() throws Exception {
        List<Emp> emps=new ArrayList<>();
        Emp emp=null;
        Connection connection = JdbcUtils.getConnection();
        String sql="select * from emp";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        ResultSet rs = preparedStatement.executeQuery();
        while(rs.next()){
            int id = rs.getInt("id");
            String name = rs.getString("name");
            int age = rs.getInt("age");
            int math = rs.getInt("math");
            int english = rs.getInt("english");
            int chinese = rs.getInt("chinese");
            emp = new Emp();
            emp.setId(id);
            emp.setEnglish(english);
            emp.setMath(math);
            emp.setChinese(chinese);
            emp.setAge(age);
            emp.setName(name);
            emps.add(emp);
        }
        System.out.println(emps);
        JdbcUtils.getClose(connection,preparedStatement,rs);
    }

}
