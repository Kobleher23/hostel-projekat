<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin - Recenzije</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; background: #f5f5f5; }
        .sadrzaj { padding: 20px; }
        h2 { margin-top: 0; }

        table { width: 100%; border-collapse: collapse; background: #fff; border-radius: 6px; overflow: hidden; }
        th { background: #2c3e50; color: #fff; padding: 10px 12px; text-align: left; font-size: 13px; }
        td { padding: 10px 12px; font-size: 13px; border-bottom: 1px solid #eee; vertical-align: top; }
        tr:last-child td { border-bottom: none; }
        tr:hover td { background: #f9f9f9; }

        .zvezde { color: #f5a623; letter-spacing: 1px; }
        .komentar-tekst { max-width: 320px; color: #444; line-height: 1.4; }
        .nema-komentara { color: #bbb; font-style: italic; }
        .nema-recenzija { color: #888; padding: 20px 0; }
    </style>
</head>
<body>

<%@ include file="nav.jsp" %>

<div class="sadrzaj">
    <h2>Sve recenzije</h2>

    <c:choose>
        <c:when test="${empty recenzije}">
            <p class="nema-recenzija">Trenutno nema recenzija u sistemu.</p>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                    <tr>
                        <th>Soba</th>
                        <th>Korisnik</th>
                        <th>Ocena</th>
                        <th>Komentar</th>
                        <th>Datum</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="r" items="${recenzije}">
                        <tr>
                            <td><strong>Soba ${r.sobaBrojSobe}</strong></td>
                            <td>${r.korisnikIme} ${r.korisnikPrezime}</td>
                            <td>
                                <span class="zvezde">
                                    <c:forEach begin="1" end="5" var="i">
                                        <c:choose>
                                            <c:when test="${i <= r.ocena}">&#9733;</c:when>
                                            <c:otherwise>&#9734;</c:otherwise>
                                        </c:choose>
                                    </c:forEach>
                                </span>
                                (${r.ocena}/5)
                            </td>
                            <td class="komentar-tekst">
                                <c:choose>
                                    <c:when test="${not empty r.komentar}">${r.komentar}</c:when>
                                    <c:otherwise><span class="nema-komentara">Bez komentara</span></c:otherwise>
                                </c:choose>
                            </td>
                            <td><fmt:formatDate value="${r.vreme}" pattern="dd.MM.yyyy. HH:mm"/></td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>
</div>

</body>
</html>
