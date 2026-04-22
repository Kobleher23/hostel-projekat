<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin - Rezervacije</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; padding: 0; background: #f5f5f5; }
        .content { padding: 20px; }
        .filter-forma { background: #fff; border: 1px solid #ddd; border-radius: 6px; padding: 16px; margin-bottom: 20px; display: flex; gap: 12px; flex-wrap: wrap; align-items: flex-end; }
        .filter-forma label { display: block; font-size: 13px; margin-bottom: 4px; }
        .filter-forma input, .filter-forma select { padding: 7px; font-size: 13px; border: 1px solid #ccc; border-radius: 3px; }
        .filter-forma button { padding: 7px 16px; }
        table { width: 100%; border-collapse: collapse; background: #fff; }
        th, td { padding: 8px 12px; text-align: left; border-bottom: 1px solid #eee; font-size: 14px; }
        th { background: #f0f0f0; }
        .btn { padding: 4px 10px; border: none; border-radius: 3px; cursor: pointer; font-size: 12px; }
        .btn-potvrdi { background: #27ae60; color: #fff; }
        .btn-odbij   { background: #e74c3c; color: #fff; }
        .btn-otkazi  { background: #e67e22; color: #fff; }
        .poruka { color: green; font-weight: bold; margin-bottom: 12px; }
        .greska { color: red;   font-weight: bold; margin-bottom: 12px; }
        .status-PENDING   { color: #e67e22; font-weight: bold; }
        .status-CONFIRMED { color: #27ae60; font-weight: bold; }
        .status-OTKAZANA  { color: #e74c3c; }
        .status-COMPLETED { color: #7f8c8d; }
        .paginacija { margin-top: 20px; display: flex; align-items: center; gap: 8px; }
        .paginacija a, .paginacija span {
            padding: 5px 12px; border: 1px solid #ccc; border-radius: 3px;
            font-size: 13px; text-decoration: none; background: #fff; color: #06c;
        }
        .paginacija a:hover { background: #e8f0fe; }
        .paginacija .trenutna { background: #2c3e50; color: #fff; border-color: #2c3e50; font-weight: bold; }
        .paginacija .disabled { color: #bbb; pointer-events: none; }
        .info-stranica { font-size: 13px; color: #666; margin-top: 8px; }
    </style>
</head>
<body>
<%@ include file="nav.jsp" %>
<div class="content">
    <h2>Sve rezervacije</h2>

    <c:if test="${not empty poruka}"><p class="poruka">${poruka}</p></c:if>
    <c:if test="${not empty greska}"><p class="greska">${greska}</p></c:if>

    <%-- Filter forma (GET) --%>
    <form class="filter-forma" method="get" action="${pageContext.request.contextPath}/admin/rezervacije">
        <div>
            <label>Status</label>
            <select name="status">
                <option value="">Svi</option>
                <option value="PENDING"   ${filter.status == 'PENDING'   ? 'selected' : ''}>PENDING</option>
                <option value="CONFIRMED" ${filter.status == 'CONFIRMED' ? 'selected' : ''}>CONFIRMED</option>
                <option value="OTKAZANA"  ${filter.status == 'OTKAZANA'  ? 'selected' : ''}>OTKAZANA</option>
                <option value="COMPLETED" ${filter.status == 'COMPLETED' ? 'selected' : ''}>COMPLETED</option>
            </select>
        </div>
        <div>
            <label>Datum od</label>
            <input type="date" name="datumOd" value="${filter.datumOd}">
        </div>
        <div>
            <label>Datum do</label>
            <input type="date" name="datumDo" value="${filter.datumDo}">
        </div>
        <div>
            <label>Soba</label>
            <select name="sobaId">
                <option value="">Sve sobe</option>
                <c:forEach var="s" items="${sobe}">
                    <option value="${s.id}" ${filter.sobaId == s.id ? 'selected' : ''}>${s.brojSobe}</option>
                </c:forEach>
            </select>
        </div>
        <button type="submit">Filtriraj</button>
        <a href="${pageContext.request.contextPath}/admin/rezervacije">Resetuj</a>
    </form>

    <c:choose>
        <c:when test="${empty stranica.stavke}">
            <p>Nema rezervacija za zadati filter.</p>
        </c:when>
        <c:otherwise>
            <p class="info-stranica">
                Prikazano ${stranica.stavke.size()} od ${stranica.ukupnoStavki} rezervacija
                (strana ${stranica.trenutnaStrana} od ${stranica.ukupnoStrana})
            </p>
            <table>
                <tr>
                    <th>ID</th><th>Korisnik</th><th>Soba</th>
                    <th>Datum od</th><th>Datum do</th>
                    <th>Cena (RSD)</th><th>Status</th><th>Akcije</th>
                </tr>
                <c:forEach var="r" items="${stranica.stavke}">
                    <tr>
                        <td>${r.id}</td>
                        <td>${r.korisnikIme} ${r.korisnikPrezime}<br><small>${r.korisnikEmail}</small></td>
                        <td>${r.sobaBrojSobe}</td>
                        <td>${r.datumOd}</td>
                        <td>${r.datumDo}</td>
                        <td>${r.ukupnaCena}</td>
                        <td><span class="status-${r.status}">${r.status}</span></td>
                        <td>
                            <c:if test="${r.status == 'PENDING'}">
                                <form method="post" action="${pageContext.request.contextPath}/admin/rezervacije/${r.id}/potvrdi" style="display:inline;">
                                    <button type="submit" class="btn btn-potvrdi">Potvrdi</button>
                                </form>
                                <form method="post" action="${pageContext.request.contextPath}/admin/rezervacije/${r.id}/odbij" style="display:inline;">
                                    <button type="submit" class="btn btn-odbij">Odbij</button>
                                </form>
                            </c:if>
                            <c:if test="${r.status == 'CONFIRMED'}">
                                <form method="post" action="${pageContext.request.contextPath}/admin/rezervacije/${r.id}/otkazi" style="display:inline;">
                                    <button type="submit" class="btn btn-otkazi">Otkaži</button>
                                </form>
                            </c:if>
                        </td>
                    </tr>
                </c:forEach>
            </table>

            <div class="paginacija">
                <c:choose>
                    <c:when test="${stranica.imaPrethodni}">
                        <a href="?strana=${stranica.prethodnаStrana}&status=${filter.status}&datumOd=${filter.datumOd}&datumDo=${filter.datumDo}&sobaId=${filter.sobaId}">&laquo; Prethodna</a>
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
                            <a href="?strana=${i}&status=${filter.status}&datumOd=${filter.datumOd}&datumDo=${filter.datumDo}&sobaId=${filter.sobaId}">${i}</a>
                        </c:otherwise>
                    </c:choose>
                </c:forEach>

                <c:choose>
                    <c:when test="${stranica.imaSledeci}">
                        <a href="?strana=${stranica.sledeciStrana}&status=${filter.status}&datumOd=${filter.datumOd}&datumDo=${filter.datumDo}&sobaId=${filter.sobaId}">Sledeća &raquo;</a>
                    </c:when>
                    <c:otherwise>
                        <span class="disabled">Sledeća &raquo;</span>
                    </c:otherwise>
                </c:choose>
            </div>

        </c:otherwise>
    </c:choose>
</div>
</body>
</html>
