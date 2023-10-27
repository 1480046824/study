<%--
  Created by IntelliJ IDEA.
  User: BxSmacte
  Date: 2022/12/19
  Time: 18:19
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<form action="/java_sspdeo/modifyServlet" method="get">
    <input name="id" value="${brand.id}" type="hidden">
    品牌名称：<input name="brandName" value="${brand.brandName}"><br>
    排序：<input name="ordered" value="${brand.ordered}"><br>
    描述信息：<textarea rows="5" cols="20" name="description">${brand.description}</textarea><br>
    状态：
    <input type="radio" name="status" value="0" checked>禁用
    <input type="radio" name="status" value="1">启用<br>

    <input type="submit" value="提交">
</form>
</body>
</html>
