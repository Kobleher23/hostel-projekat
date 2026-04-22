<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Poruke - Hostel</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; padding: 20px; background: #f5f5f5; }
        .wrapper { max-width: 680px; margin: 0 auto; }
        header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
        h2 { margin: 0; }
        .chat { background: #fff; border: 1px solid #ddd; border-radius: 6px; padding: 16px; min-height: 200px; margin-bottom: 16px; }
        .poruka-red { margin-bottom: 12px; }
        .poruka-red.korisnik { text-align: right; }
        .poruka-red.admin { text-align: left; }
        .balon {
            display: inline-block; padding: 8px 14px; border-radius: 16px;
            max-width: 75%; font-size: 14px; word-wrap: break-word;
        }
        .korisnik .balon { background: #d1e8ff; }
        .admin .balon    { background: #e8e8e8; }
        .vreme { font-size: 11px; color: #999; margin-top: 3px; }
        .sender { font-size: 12px; color: #666; margin-bottom: 2px; }
        .forma-slanje { background: #fff; border: 1px solid #ddd; border-radius: 6px; padding: 16px; }
        .forma-slanje textarea { width: 100%; padding: 8px; box-sizing: border-box; border: 1px solid #ccc; border-radius: 4px; font-size: 14px; resize: vertical; }
        .forma-slanje button { margin-top: 8px; padding: 8px 20px; background: #06c; color: #fff; border: none; border-radius: 4px; cursor: pointer; }
        .greska { color: red; font-weight: bold; margin-bottom: 10px; }
        .nema-poruka { color: #888; font-style: italic; }
        .nazad { color: #06c; }
    </style>
</head>
<body>
<div class="wrapper">
    <header>
        <h2>Poruke sa adminom</h2>
        <a class="nazad" href="${pageContext.request.contextPath}/korisnik/sobe">&larr; Nazad na sobe</a>
    </header>

    <c:if test="${not empty greska}"><p class="greska">${greska}</p></c:if>

    <div class="chat">
        <c:choose>
            <c:when test="${empty poruke}">
                <p class="nema-poruka">Još nema poruka. Pošaljite prvu poruku adminu.</p>
            </c:when>
            <c:otherwise>
                <c:forEach var="p" items="${poruke}">
                    <div class="poruka-red ${p.posiljalacTip == 'KORISNIK' ? 'korisnik' : 'admin'}">
                        <div class="sender">
                            <c:choose>
                                <c:when test="${p.posiljalacTip == 'KORISNIK'}">Vi</c:when>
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
        <form method="post" action="${pageContext.request.contextPath}/korisnik/poruke">
            <textarea name="tekst" rows="3" placeholder="Napišite poruku adminu..." required></textarea>
            <button type="submit">Pošalji</button>
        </form>
    </div>
</div>
</body>
</html>
