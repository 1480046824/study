package com.yq.response;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.PrintWriter;

/**
 * 解决乱码
 * 写响应体
 */
@WebServlet("/respdemo4")
public class ResponseDemo4 extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//获取字节输出流
        FileInputStream fileInputStream = new FileInputStream("C:\\Users\\14800\\Pictures\\Feedback\\{1C14BCC0-8548-4AE2-A821-D17C99EDBCDF}\\001.png");
        ServletOutputStream outputStreams = response.getOutputStream();
        byte[] bytes = new byte[1024];
        int len=0;
        while((len=fileInputStream.read(bytes)) != -1){
            outputStreams.write(bytes,0,len);
        }

    }


    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        this.doPost(request,response);
    }
}