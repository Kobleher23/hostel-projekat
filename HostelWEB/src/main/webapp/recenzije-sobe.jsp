<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Recenzije - Soba ${soba.brojSobe}</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; padding: 20px; background: #f5f5f5; }
        header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 24px; }
        h1 { margin: 0; }
        .nav-links a { color: #06c; text-decoration: none; margin-left: 12px; }
        .nav-links a:hover { text-decoration: underline; }

        .wrapper { max-width: 720px; }

        .soba-info {
            background: #fff;
            border: 1px solid #ddd;
            border-radius: 6px;
            padding: 16px 20px;
            margin-bottom: 24px;
        }
        .soba-info h2 { margin: 0 0 8px 0; }
        .soba-info p  { margin: 3px 0; font-size: 14px; color: #555; }

        .prosek-box {
            display: inline-flex;
            align-items: center;
            gap: 8px;
            background: #fffbe6;
            border: 1px solid #f5c518;
            border-radius: 6px;
            padding: 8px 14px;
            margin-bottom: 20px;
        }
        .prosek-box .broj { font-size: 22px; font-weight: bold; color: #333; }
        .prosek-box .zvezde { font-size: 20px; color: #f5a623; letter-spacing: 2px; }
        .prosek-box .ukupno { font-size: 13px; color: #888; }

        .nema-recenzija { color: #888; font-style: italic; margin-top: 10px; }

        .recenzija-kartica {
            background: #fff;
            border: 1px solid #ddd;
            border-radius: 6px;
            padding: 16px 20px;
            margin-bottom: 14px;
        }
        .recenzija-header {
            display: flex;
            justify-content: space-between;
            align-items: center;
            margin-bottom: 8px;
        }
        .recenzija-header .korisnik { font-weight: bold; font-size: 15px; }
        .recenzija-header .datum    { font-size: 12px; color: #aaa; }
        .zvezde-ocena { font-size: 18px; color: #f5a623; letter-spacing: 2px; margin-bottom: 6px; }
        .komentar { font-size: 14px; color: #444; line-height: 1.5; }
        .komentar-prazan { font-size: 13px; color: #bbb; font-style: italic; }
    </style>
</head>
<body>

<header>
    <h1>Recenzije — Soba ${soba.brojSobe}</h1>
    <div class="nav-links">
        <a href="${pageContext.request.contextPath}/">&larr; Početna</a>
        <sec:authorize access="isAuthenticated()">
            &nbsp;|&nbsp;
            <a href="${pageContext.request.contextPath}/korisnik/sobe">Sobe</a>
            &nbsp;|&nbsp;
            <a href="${pageContext.request.contextPath}/logout">Odjavi se</a>
        </sec:authorize>
        <sec:authorize access="!isAuthenticated()">
            &nbsp;|&nbsp;
            <a href="${pageContext.request.contextPath}/login.jsp">Prijavi se</a>
        </sec:authorize>
    </div>
</header>

<div class="wrapper">

    <div class="soba-info">
        <h2>Soba ${soba.brojSobe}</h2>
        <p><strong>Tip:</strong> ${soba.tipSobeNaziv}</p>
        <p><strong>Kapacitet:</strong> ${soba.kapacitet} osoba</p>
        <p><strong>Cena po noći:</strong> ${soba.cenaPoNoci} RSD</p>
    </div>

    <c:choose>
        <c:when test="${soba.prosecnaOcena != null}">
            <div class="prosek-box">
                <span class="broj"><fmt:formatNumber value="${soba.prosecnaOcena}" maxFractionDigits="1"/></span>
                <span class="zvezde">
                    <c:forEach begin="1" end="5" var="i">
                        <c:choose>
                            <c:when test="${i <= soba.prosecnaOcena}">&#9733;</c:when>
                            <c:otherwise>&#9734;</c:otherwise>
                        </c:choose>
                    </c:forEach>
                </span>
                <span class="ukupno">${recenzije.size()} recenzija</span>
            </div>
        </c:when>
        <c:otherwise>
            <p class="nema-recenzija">Ova soba još nema recenzija.</p>
        </c:otherwise>
    </c:choose>

    <c:forEach var="r" items="${recenzije}">
        <div class="recenzija-kartica">
            <div class="recenzija-header">
                <span class="korisnik">${r.korisnikIme} ${r.korisnikPrezime}</span>
                <span class="datum"><fmt:formatDate value="${r.vreme}" pattern="dd.MM.yyyy."/></span>
            </div>
            <div class="zvezde-ocena">
                <c:forEach begin="1" end="5" var="i">
                    <c:choose>
                        <c:when test="${i <= r.ocena}">&#9733;</c:when>
                        <c:otherwise>&#9734;</c:otherwise>
                    </c:choose>
                </c:forEach>
                (${r.ocena}/5)
            </div>
            <c:choose>
                <c:when test="${not empty r.komentar}">
                    <p class="komentar">${r.komentar}</p>
                </c:when>
                <c:otherwise>
                    <p class="komentar-prazan">Korisnik nije ostavio komentar.</p>
                </c:otherwise>
            </c:choose>
        </div>
    </c:forEach>

</div>
</body>
</html>
