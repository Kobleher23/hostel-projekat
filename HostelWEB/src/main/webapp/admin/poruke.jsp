<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin - Poruke</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; background: #f5f5f5; }
        .content { padding: 20px; }
        h2 { margin-top: 0; }
        table { width: 100%; border-collapse: collapse; background: #fff; border-radius: 6px; overflow: hidden; border: 1px solid #ddd; }
        th, td { padding: 10px 14px; border-bottom: 1px solid #eee; font-size: 14px; text-align: left; }
        th { background: #f0f0f0; font-weight: bold; }
        tr:last-child td { border-bottom: none; }
        .btn { display: inline-block; padding: 5px 12px; background: #06c; color: #fff; text-decoration: none; border-radius: 4px; font-size: 13px; }
        .nema { color: #888; font-style: italic; }
        .poslednja { color: #555; font-size: 13px; max-width: 300px; overflow: hidden; text-overflow: ellipsis; white-space: nowrap; }
    </style>
</head>
<body>
<%@ include file="nav.jsp" %>
<div class="content">
    <h2>Poruke korisnika</h2>

    <c:choose>
        <c:when test="${empty razgovori}">
            <p class="nema">Nema poruka.</p>
        </c:when>
        <c:otherwise>
            <table>
                <tr>
                    <th>Korisnik</th>
                    <th>Email</th>
                    <th>Poslednja poruka</th>
                    <th>Akcija</th>
                </tr>
                <c:forEach var="entry" items="${razgovori}">
                    
                    <c:set var="delovi" value="${entry.key.split(';')}" />
                    <c:set var="kid"    value="${delovi[0]}" />
                    <c:set var="kime"   value="${delovi[1]}" />
                    <c:set var="kemail" value="${delovi[2]}" />
                    <c:set var="poruke" value="${entry.value}" />
                    <tr>
                        <td>${kime}</td>
                        <td>${kemail}</td>
                        <td>
                            <c:if test="${not empty poruke}">
                            <c:forEach var="poruka" items="${poruke }">
                                <c:set var="zadnja" value="${poruka}" />
                                <span class="poslednja">${zadnja.tekst}</span>
                                <br><small style="color:#999">${zadnja.vreme}</small>
                                </c:forEach>
                            </c:if>
                        </td>
                        <td>
                            <a class="btn" href="${pageContext.request.contextPath}/admin/poruke/${kid}">Otvori razgovor</a>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>
