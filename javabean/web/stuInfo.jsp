<%--
  Created by IntelliJ IDEA.
  User: 30408
  Date: 2025/4/25
  Time: 11:27
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
<title>学生信息</title>
</head>
<body>
<%request.setCharacterEncoding("UTF-8");%>
<jsp:useBean id="student" class="cn.itcast.Student"></jsp:useBean>
<jsp:setProperty name="小米" property="*"></jsp:setProperty>

<div>
    <ul>
        <li>
            姓名：<jsp:getProperty name="student" property="name"></jsp:getProperty>
        </li>
        <li>
            年龄：<jsp:getProperty name="student" property="age"></jsp:getProperty>
        </li>
        <li>
            性别：<jsp:getProperty name="student" property="sex"></jsp:getProperty>
        </li>

    </ul>
</div>
</body>
</html>