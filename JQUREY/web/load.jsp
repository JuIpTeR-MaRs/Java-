<%--
  Created by IntelliJ IDEA.
  User: 30408
  Date: 2025/6/6
  Time: 10:27
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
    <script type="text/javascript" src="${pageContext.request.contextPath}/js/jquery-3.7.1js"></script>
</head>
<body>
<button id="btn">加载数据</button>
<div id="box"></div>
<script typr="text/javascript">
    $('btn').click(function () {
        $('#box').load('http://localhost:8080/JQUREY/target.jsp')
    })
</script>
</body>
</html>
