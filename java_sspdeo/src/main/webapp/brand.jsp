<%--
  Created by IntelliJ IDEA.
  User: BxSmacte
  Date: 2022/12/18
  Time: 14:08
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<html>
<head>
    <meat charset="utf-8"/>
    <title>Title</title>
</head>
<body>
<h1>${user.username}",欢迎你"</h1>
<input type="button" value="新增" id="add" ><br>
<hr>
<table border="1" width="800" celspacing="0">
    <caption>品牌描述</caption>
    <tr>
        <th>id</th>
        <th>品牌名称</th>
        <th>序列号</th>
        <th>品牌描述</th>
        <th>状态</th>
        <th>操作</th>
    </tr>
    <c:forEach items="${brands}" var="brand" varStatus="status">
        <tr align="center">
            <td>${status.count}</td>
            <td>${brand.brandName}</td>
            <td>${brand.ordered}</td>
            <td>${brand.description}</td>
            <td>${brand.status}</td>
            <td><a href="/java_sspdeo/selectByIdServlet?id=${brand.id}" >修改</a>&nbsp;&nbsp;<a href="/java_sspdeo/deleteServlet?id=${brand.id}">删除</a> </td>
        </tr>
    </c:forEach>
</table>
<script>
    document. getElementById("add").onclick=function(){
        location.href="/java_sspdeo/addBrand.jsp"
    }
</script>
</body>
</html>
