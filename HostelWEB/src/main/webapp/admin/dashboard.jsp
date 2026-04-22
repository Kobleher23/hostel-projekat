<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin - Dashboard</title>
    <style>
        body { font-family: Arial, Helvetica, sans-serif; padding: 24px; }
        a { color: #c00; }
    </style>
</head>
<body>
    <h2>Admin Dashboard</h2>
    <p>Dobrodošli, <sec:authentication property="name"/>!</p>

    <a href="${pageContext.request.contextPath}/logout">Odjavi se</a>
</body>
</html>
