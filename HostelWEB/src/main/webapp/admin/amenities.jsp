<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin - Amenities</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; background: #f5f5f5; }
        .content { padding: 20px; max-width: 600px; }
        .dodaj-forma { background: #fff; border: 1px solid #ddd; border-radius: 6px; padding: 16px; margin-bottom: 20px; display: flex; gap: 10px; }
        .dodaj-forma input { flex: 1; padding: 7px; border: 1px solid #ccc; border-radius: 3px; }
        .dodaj-forma button { padding: 7px 16px; }
        table { width: 100%; border-collapse: collapse; background: #fff; }
        th, td { padding: 8px 12px; border-bottom: 1px solid #eee; font-size: 14px; }
        th { background: #f0f0f0; }
        .btn { padding: 4px 10px; border: none; border-radius: 3px; cursor: pointer; font-size: 12px; }
        .btn-izmeni { background: #27ae60; color: #fff; }
        .btn-obrisi { background: #e74c3c; color: #fff; }
        .poruka { color: green; font-weight: bold; }
        .greska { color: red;   font-weight: bold; }
    </style>
</head>
<body>
<%@ include file="nav.jsp" %>
<div class="content">
    <h2>Amenities</h2>

    <c:if test="${not empty poruka}"><p class="poruka">${poruka}</p></c:if>
    <c:if test="${not empty greska}"><p class="greska">${greska}</p></c:if>

    <form class="dodaj-forma" method="post" action="${pageContext.request.contextPath}/admin/amenities">
        <input type="text" name="naziv" placeholder="Naziv novog amenity-a..." required>
        <button type="submit">Dodaj</button>
    </form>

    <table>
        <tr><th>ID</th><th>Naziv</th><th>Akcije</th></tr>
        <c:forEach var="a" items="${amenities}">
            <tr>
                <td>${a.id}</td>
                <td>
                    <form method="post" action="${pageContext.request.contextPath}/admin/amenities/${a.id}/izmeni" style="display:flex;gap:8px;">
                        <input type="text" name="naziv" value="${a.naziv}" style="flex:1;">
                        <button type="submit" class="btn btn-izmeni">Sačuvaj</button>
                    </form>
                </td>
                <td>
                    <form method="post" action="${pageContext.request.contextPath}/admin/amenities/${a.id}/obrisi">
                        <button type="submit" class="btn btn-obrisi"
                                onclick="return confirm('Obrisati amenity?')">Obriši</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>
</div>
</body>
</html>
