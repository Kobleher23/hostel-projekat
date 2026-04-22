<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin - Sobe</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; padding: 0; background: #f5f5f5; }
        .content { padding: 20px; }
        table { width: 100%; border-collapse: collapse; background: #fff; }
        th, td { padding: 8px 12px; text-align: left; border-bottom: 1px solid #eee; font-size: 14px; }
        th { background: #f0f0f0; }
        .btn { padding: 4px 10px; border: none; border-radius: 3px; cursor: pointer; font-size: 12px; text-decoration: none; display: inline-block; }
        .btn-nova    { background: #2980b9; color: #fff; padding: 8px 16px; font-size: 14px; }
        .btn-izmeni  { background: #27ae60; color: #fff; }
        .btn-obrisi  { background: #e74c3c; color: #fff; }
        .poruka { color: green; font-weight: bold; margin-bottom: 12px; }
        .greska { color: red;   font-weight: bold; margin-bottom: 12px; }
        .status-AVAILABLE   { color: green; }
        .status-OCCUPIED    { color: red; }
        .status-MAINTENANCE { color: orange; }
    </style>
</head>
<body>
<%@ include file="nav.jsp" %>
<div class="content">
    <h2>Upravljanje sobama</h2>

    <c:if test="${not empty poruka}"><p class="poruka">${poruka}</p></c:if>
    <c:if test="${not empty greska}"><p class="greska">${greska}</p></c:if>

    <a class="btn btn-nova" href="${pageContext.request.contextPath}/admin/sobe/nova">+ Dodaj sobu</a>

    <br><br>

    <c:choose>
        <c:when test="${empty sobe}">
            <p>Nema soba u sistemu.</p>
        </c:when>
        <c:otherwise>
            <table>
                <tr>
                    <th>Broj</th><th>Tip</th><th>Kapacitet</th><th>Cena/noć</th>
                    <th>Status</th><th>Amenities</th><th>Akcije</th>
                </tr>
                <c:forEach var="s" items="${sobe}">
                    <tr>
                        <td>${s.brojSobe}</td>
                        <td>${s.tipSobeNaziv}</td>
                        <td>${s.kapacitet}</td>
                        <td>${s.cenaPoNoci} RSD</td>
                        <td><span class="status-${s.status}">${s.status}</span></td>
                        <td>
                            <c:forEach var="a" items="${s.amenityNazivi}" varStatus="st">
                                ${a}<c:if test="${!st.last}">, </c:if>
                            </c:forEach>
                        </td>
                        <td>
                            <a class="btn btn-izmeni" href="${pageContext.request.contextPath}/admin/sobe/${s.id}/izmeni">Izmeni</a>
                            <form method="post" action="${pageContext.request.contextPath}/admin/sobe/${s.id}/obrisi" style="display:inline;">
                                <button type="submit" class="btn btn-obrisi"
                                        onclick="return confirm('Obrisati sobu ${s.brojSobe}?')">Obriši</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>
