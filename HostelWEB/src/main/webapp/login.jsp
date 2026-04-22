<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Hostel - Prijava</title>
    <style>
        body { font-family: Arial, Helvetica, sans-serif; background: #ffffff; }
        .container { max-width: 420px; margin: 6% auto; padding: 16px; }
        label { display:block; margin-top:8px; }
        input { width:100%; padding:8px; margin-top:4px; box-sizing:border-box; }
        button { margin-top:12px; padding:8px 12px; }
        .error { color: red; margin-top: 8px; }
        .success { color: green; margin-top: 8px; }
    </style>
</head>
<body>
    <div class="container">
        <h2>Prijava</h2>

        <c:if test="${param.error != null}">
            <p class="error">Pogrešan email ili lozinka.</p>
        </c:if>
        <c:if test="${param.logout != null}">
            <p class="success">Uspešno ste se odjavili.</p>
        </c:if>
        <c:if test="${param.registered != null}">
            <p class="success">Registracija uspešna. Možete se prijaviti.</p>
        </c:if>

        <form action="${pageContext.request.contextPath}/login" method="post">
            <label for="username">Email</label>
            <input type="text" id="username" name="username" autocomplete="username">

            <label for="password">Lozinka</label>
            <input type="password" id="password" name="password" autocomplete="current-password">

            <button type="submit">Prijavi se</button>
        </form>

        <p>Nemate nalog? <a href="${pageContext.request.contextPath}/registracija.jsp">Registrujte se</a></p>
    </div>
</body>
</html>
