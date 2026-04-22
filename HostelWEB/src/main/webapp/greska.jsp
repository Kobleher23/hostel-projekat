<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page isErrorPage="true" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Greška</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; padding: 40px; background: #f5f5f5; }
        .box { background: #fff; border: 1px solid #ddd; border-radius: 6px; padding: 24px;
               max-width: 600px; margin: 40px auto; }
        h2 { color: #e74c3c; margin-top: 0; }
        .poruka { color: #555; margin: 16px 0; }
        a { color: #2980b9; text-decoration: none; }
        a:hover { text-decoration: underline; }
    </style>
</head>
<body>
<div class="box">
    <h2>Došlo je do greške</h2>
    <p class="poruka">${not empty poruka ? poruka : "Neočekivana greška. Pokušajte ponovo."}</p>
    <p><a href="${pageContext.request.contextPath}/">Nazad na početnu</a></p>
</div>
</body>
</html>
