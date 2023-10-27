package com.yq.request;

;



import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLDecoder;
import java.net.URLEncoder;


/**
 *  通用型解决乱码
 */
@WebServlet( "/reqdemo4")
public class RequsetDemo4 extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //通用型解决乱码
        String username = request.getParameter("username");
        /*String encode = URLEncoder.encode(username, "UTF-8");
        System.out.println(encode);
        String decode = URLDecoder.decode(username, "UTF-8");
        System.out.println(decode);
        */
        byte[] bytes = username.getBytes("ISO-8859-1");
        String s = new String(bytes, "UTF-8");
        System.out.println(s);

    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
this.doPost(request,response);
    }
}
