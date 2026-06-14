<%@ page language="java" contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head><title>Title</title></head>
<body>
<fieldset>
    <c:if test="${param.action == 'mon'}">周一了，上早八了</c:if>
    <c:if test="${param.action == 'tues'}">周二了，上早八了，今天满课，上到晚上九点半，要似了</c:if>
    <c:if test="${param.action == 'wed'}">星期三，下午要值班</c:if>
    <c:if test="${param.action == 'thu'}">星期四，只要上半天，爽！</c:if>
    <c:if test="${param.action == 'fri'}">星期五，只需要上一节web，回家</c:if>
    <c:if test="${param.action == 'sat'}">木大木大</c:if>
    <c:if test="${param.action == 'sun'}">不想去学校啊---</c:if>
</fieldset>
</body>
</html>
