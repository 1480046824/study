package com.yq.druid;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.*;

/**
 * 开启事务和用druid连接池
 */

public class DruidDemo1 {
    public static void main(String[] args) {
        Connection conn=null;
        PreparedStatement pstmt =null;
        ResultSet rs =null;
        List<Brand> list= new ArrayList<Brand>();
        try {
            conn=DruidUtils.getConnection1();
            conn.setAutoCommit(false);
            String sql="select * from td_brand";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while(rs.next()){
                Integer id = rs.getInt("id");
                String brandName = rs.getString("brand_name");
                Integer ordered = rs.getInt("ordered");
                String description = rs.getString("description");
                Integer status = rs.getInt("STATUS");
                Brand brand = new Brand();
                brand.setId(id);
                brand.setBrandName(brandName);
                brand.setDescription(description);
                brand.setOrdered(ordered);
                brand.setStatus(status);
                list.add(brand);
            }
            conn.commit();
        } catch (SQLException throwables) {
            try {
                conn.rollback();
            } catch (SQLException e) {
                e.printStackTrace();
            }
            throwables.printStackTrace();
        }finally{DruidUtils.getClose(rs,pstmt,conn);}
        System.out.println(list);
    }
}
