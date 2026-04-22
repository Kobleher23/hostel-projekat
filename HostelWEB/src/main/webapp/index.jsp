<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="fmt" uri="jakarta.tags.fmt"%>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Hostel - Dostupne sobe</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; padding: 20px; background: #f5f5f5; }
        header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 24px; }
        h1 { margin: 0; }
        .nav-links { display: flex; align-items: center; gap: 12px; }
        .nav-links a { color: #06c; text-decoration: none; }
        .nav-links a:hover { text-decoration: underline; }
        .sobe-grid { display: flex; flex-wrap: wrap; gap: 16px; }
        .kartica {
            background: #fff;
            border: 1px solid #ddd;
            border-radius: 6px;
            padding: 0;
            width: 280px;
            overflow: hidden;
        }
        .kartica-slika {
            width: 100%; height: 180px;
            object-fit: cover; display: block;
        }
        .kartica-body { padding: 14px 16px 16px; }
        .kartica h3 { margin: 0 0 8px 0; }
        .kartica p { margin: 4px 0; font-size: 14px; }
        .amenity-lista { font-size: 13px; color: #555; }
        .nema-soba { color: #888; }
        .btn-rezervisi {
            display: inline-block; margin-top: 10px; padding: 7px 14px;
            background: #06c; color: #fff; text-decoration: none;
            border-radius: 4px; font-size: 13px;
        }
        .ocena-link { display: block; margin-top: 8px; text-decoration: none; font-size: 14px; }
        .ocena-link .zvezde { color: #f5a623; letter-spacing: 1px; }
        .ocena-link .ocena-broj { color: #333; font-weight: bold; margin-left: 4px; }
        .ocena-link .nema { color: #bbb; font-style: italic; }
        .ocena-link:hover .nema, .ocena-link:hover .zvezde { opacity: 0.75; }
        .info-login {
            display: inline-block; margin-top: 10px; font-size: 12px;
            color: #888; font-style: italic;
        }
        .login-napomena {
            background: #fff3cd; border: 1px solid #ffc107;
            border-radius: 4px; padding: 10px 16px;
            margin-bottom: 20px; font-size: 14px;
        }
        .login-napomena a { color: #06c; }
        .paginacija { margin-top: 24px; display: flex; align-items: center; gap: 10px; }
        .paginacija a, .paginacija span {
            padding: 6px 14px; border: 1px solid #ccc; border-radius: 4px;
            font-size: 13px; text-decoration: none; background: #fff; color: #06c;
        }
        .paginacija a:hover { background: #e8f0fe; }
        .paginacija .trenutna { background: #06c; color: #fff; border-color: #06c; font-weight: bold; }
        .paginacija .disabled { color: #bbb; pointer-events: none; }
    </style>
</head>
<body>

<header>
    <h1>Dostupne sobe</h1>
    <div class="nav-links">
        <sec:authorize access="isAuthenticated()">
            Prijavljeni: <strong><sec:authentication property="name"/></strong>
            &nbsp;|&nbsp;
            <a href="${pageContext.request.contextPath}/korisnik/poruke">Poruke</a>
            &nbsp;|&nbsp;
            <a href="${pageContext.request.contextPath}/logout">Odjavi se</a>
        </sec:authorize>
        <sec:authorize access="!isAuthenticated()">
            <a href="${pageContext.request.contextPath}/login.jsp">Prijavi se</a>
            &nbsp;|&nbsp;
            <a href="${pageContext.request.contextPath}/registracija.jsp">Registruj se</a>
        </sec:authorize>
    </div>
</header>

<sec:authorize access="!isAuthenticated()">
    <div class="login-napomena">
        Da biste rezervisali sobu, potrebno je da se <a href="${pageContext.request.contextPath}/login.jsp">prijavite</a>
        ili <a href="${pageContext.request.contextPath}/registracija.jsp">registrujete</a>.
    </div>
</sec:authorize>

<c:choose>
    <c:when test="${empty stranica.stavke}">
        <p class="nema-soba">Trenutno nema soba u sistemu.</p>
    </c:when>
    <c:otherwise>
        <div class="sobe-grid">
            <c:forEach var="soba" items="${stranica.stavke}">
                <div class="kartica">
                    <img class="kartica-slika"
                         src="${pageContext.request.contextPath}/images/soba${soba.brojSobe}.jpg"
                         alt="Soba ${soba.brojSobe}"
                         onerror="this.style.display='none'">
                    <div class="kartica-body">
                    <h3>Soba ${soba.brojSobe}</h3>
                    <p><strong>Tip:</strong> ${soba.tipSobeNaziv}</p>
                    <p><strong>Kapacitet:</strong> ${soba.kapacitet} osoba</p>
                    <p><strong>Cena po noći:</strong> ${soba.cenaPoNoci} RSD</p>
                    <c:if test="${not empty soba.opis}">
                        <p><strong>Opis:</strong> ${soba.opis}</p>
                    </c:if>
                    <c:if test="${not empty soba.amenityNazivi}">
                        <p><strong>Sadržaj:</strong>
                            <span class="amenity-lista">
                                <c:forEach var="a" items="${soba.amenityNazivi}" varStatus="st">
                                    ${a}<c:if test="${!st.last}">, </c:if>
                                </c:forEach>
                            </span>
                        </p>
                    </c:if>
                    <a class="ocena-link" href="${pageContext.request.contextPath}/recenzije/${soba.id}">
                        <c:choose>
                            <c:when test="${soba.prosecnaOcena != null}">
                                <span class="zvezde">
                                    <c:forEach begin="1" end="5" var="i">
                                        <c:choose>
                                            <c:when test="${i <= soba.prosecnaOcena}">&#9733;</c:when>
                                            <c:otherwise>&#9734;</c:otherwise>
                                        </c:choose>
                                    </c:forEach>
                                </span>
                                <span class="ocena-broj"><fmt:formatNumber value="${soba.prosecnaOcena}" maxFractionDigits="1"/>/5</span>
                            </c:when>
                            <c:otherwise>
                                <span class="nema">&#9734;&#9734;&#9734;&#9734;&#9734; Nema ocena</span>
                            </c:otherwise>
                        </c:choose>
                    </a>

                    <sec:authorize access="hasRole('ADMIN')">
                        <span class="info-login">Admin nalog — rezervacije nisu dostupne</span>
                    </sec:authorize>
                    <sec:authorize access="!hasRole('ADMIN')">
                        <a class="btn-rezervisi"
                           href="${pageContext.request.contextPath}/korisnik/sobe/${soba.id}">
                            Rezerviši
                        </a>
                        <sec:authorize access="!isAuthenticated()">
                            <span class="info-login">(prijava obavezna)</span>
                        </sec:authorize>
                    </sec:authorize>
                    </div>
                </div>
            </c:forEach>
        </div>

        <div class="paginacija">
            <c:choose>
                <c:when test="${stranica.imaPrethodni}">
                    <a href="?strana=${stranica.prethodnаStrana}">&laquo; Prethodna</a>
                </c:when>
                <c:otherwise>
                    <span class="disabled">&laquo; Prethodna</span>
                </c:otherwise>
            </c:choose>

            <c:forEach begin="1" end="${stranica.ukupnoStrana}" var="i">
                <c:choose>
                    <c:when test="${i == stranica.trenutnaStrana}">
                        <span class="trenutna">${i}</span>
                    </c:when>
                    <c:otherwise>
                        <a href="?strana=${i}">${i}</a>
                    </c:otherwise>
                </c:choose>
            </c:forEach>

            <c:choose>
                <c:when test="${stranica.imaSledeci}">
                    <a href="?strana=${stranica.sledeciStrana}">Sledeća &raquo;</a>
                </c:when>
                <c:otherwise>
                    <span class="disabled">Sledeća &raquo;</span>
                </c:otherwise>
            </c:choose>
        </div>

    </c:otherwise>
</c:choose>

</body>
</html>
