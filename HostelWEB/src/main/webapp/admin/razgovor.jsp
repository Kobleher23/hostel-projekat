<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin - Razgovor</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; background: #f5f5f5; }
        .content { padding: 20px; max-width: 720px; }
        h2 { margin-top: 0; }
        .nazad { color: #06c; font-size: 14px; }
        .chat { background: #fff; border: 1px solid #ddd; border-radius: 6px; padding: 16px; min-height: 200px; margin-bottom: 16px; }
        .poruka-red { margin-bottom: 12px; }
        .poruka-red.korisnik { text-align: left; }
        .poruka-red.admin    { text-align: right; }
        .balon {
            display: inline-block; padding: 8px 14px; border-radius: 16px;
            max-width: 75%; font-size: 14px; word-wrap: break-word;
        }
        .korisnik .balon { background: #d1e8ff; }
        .admin .balon    { background: #d4edda; }
        .vreme  { font-size: 11px; color: #999; margin-top: 3px; }
        .sender { font-size: 12px; color: #666; margin-bottom: 2px; }
        .forma-slanje { background: #fff; border: 1px solid #ddd; border-radius: 6px; padding: 16px; }
        .forma-slanje textarea { width: 100%; padding: 8px; box-sizing: border-box; border: 1px solid #ccc; border-radius: 4px; font-size: 14px; resize: vertical; }
        .forma-slanje button { margin-top: 8px; padding: 8px 20px; background: #28a745; color: #fff; border: none; border-radius: 4px; cursor: pointer; }
        .greska { color: red; font-weight: bold; margin-bottom: 10px; }
        .nema-poruka { color: #888; font-style: italic; }
    </style>
</head>
<body>
<%@ include file="nav.jsp" %>
<div class="content">
    <h2>Razgovor sa korisnikom</h2>
    <p><a class="nazad" href="${pageContext.request.contextPath}/admin/poruke">&larr; Nazad na sve poruke</a></p>

    <c:if test="${not empty greska}"><p class="greska">${greska}</p></c:if>

    <div class="chat">
        <c:choose>
            <c:when test="${empty poruke}">
                <p class="nema-poruka">Nema poruka u ovom razgovoru.</p>
            </c:when>
            <c:otherwise>
                <c:forEach var="p" items="${poruke}">
                    <div class="poruka-red ${p.posiljalacTip == 'KORISNIK' ? 'korisnik' : 'admin'}">
                        <div class="sender">
                            <c:choose>
                                <c:when test="${p.posiljalacTip == 'KORISNIK'}">${p.korisnikIme} ${p.korisnikPrezime}</c:when>
                                <c:otherwise>Admin</c:otherwise>
                            </c:choose>
                        </div>
                        <div class="balon">${p.tekst}</div>
                        <div class="vreme">${p.vreme}</div>
                    </div>
                </c:forEach>
            </c:otherwise>
        </c:choose>
    </div>

    <div class="forma-slanje">
        <form method="post" action="${pageContext.request.contextPath}/admin/poruke/${korisnikId}/odgovori">
            <textarea name="tekst" rows="3" placeholder="Odgovorite korisniku..." required></textarea>
            <button type="submit">Pošalji odgovor</button>
        </form>
    </div>
</div>
</body>
</html>
