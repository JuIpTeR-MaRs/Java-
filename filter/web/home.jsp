<%--
  Created by IntelliJ IDEA.
  User: 30408
  Date: 2025/5/9
  Time: 11:41
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head><title>显示登录的用户信息</title></head>
<body>
<br /><h3 align="center">欢迎光临</h3>
<br /><br />
<c:choose>
  <c:when test="${sessionScope.user==null }">
    <a href="/filter/login.jsp">用户登录</a>
  </c:when>
  <c:otherwise>
    欢迎你，${sessionScope.user.username }!
    <a href="/filter/LogoutServlet">注销</a>
  </c:otherwise>
</c:choose>
<hr />
</body>
</html>
