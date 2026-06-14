<%--
  Created by IntelliJ IDEA.
  User: 30408
  Date: 2025/4/25
  Time: 11:47
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<%request.setCharacterEncoding("UTF-8");%>
<jsp:useBean id="book" class="cn.itcast.Book" scope="page">
    <jsp:setProperty name="book" property="*"></jsp:setProperty>
</jsp:useBean>
<table align="center" width="400">
    <tr>
        <td align="center">名称：<jsp:getProperty property="bookName" name="book"/></td>
    </tr>
    </tr>
    <td align="center">价格：<jsp:getProperty property="price" name="book"/></td>
    </tr>
    </tr>
    <td align="center">作者：<jsp:getProperty property="author" name="book"/></td>
    </tr>
</table>
</body>

</html>
