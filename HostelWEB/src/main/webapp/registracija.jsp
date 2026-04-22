<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Hostel - Registracija</title>
    <style>
        body { font-family: Arial, Helvetica, sans-serif; background: #ffffff; }
        .container { max-width: 420px; margin: 4% auto; padding: 16px; }
        label { display:block; margin-top:8px; }
        input { width:100%; padding:8px; margin-top:4px; box-sizing:border-box; }
        button { margin-top:12px; padding:8px 12px; }
        .error { color: red; margin-top: 8px; }
        .success { color: green; margin-top: 8px; }
        a { color: #06c; }
    </style>
</head>
<body>
    <div class="container">
        <h2>Registracija</h2>

        <c:if test="${param.greska != null}">
            <p class="error">Email adresa je već registrovana.</p>
        </c:if>

        <form action="${pageContext.request.contextPath}/registracija" method="post">
            <label for="ime">Ime</label>
            <input type="text" id="ime" name="ime" required>

            <label for="prezime">Prezime</label>
            <input type="text" id="prezime" name="prezime" required>

            <label for="email">Email</label>
            <input type="email" id="email" name="email" required>

            <label for="telefon">Telefon</label>
            <input type="text" id="telefon" name="telefon">

            <label for="lozinka">Lozinka</label>
            <input type="password" id="lozinka" name="lozinka" required>

            <button type="submit">Registruj se</button>
        </form>

        <p>Već imate nalog? <a href="${pageContext.request.contextPath}/login.jsp">Prijavite se</a></p>
    </div>
</body>
</html>
