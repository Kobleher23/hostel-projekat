<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin - Dashboard</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; padding: 0; background: #f5f5f5; }
        .content { padding: 20px; }
        .stats { display: flex; gap: 16px; margin-bottom: 28px; flex-wrap: wrap; }
        .stat-card { background: #fff; border: 1px solid #ddd; border-radius: 6px; padding: 16px 24px; min-width: 180px; }
        .stat-card .broj { font-size: 32px; font-weight: bold; margin: 4px 0; }
        .stat-card .opis { font-size: 13px; color: #666; }
        .stat-pending   .broj { color: #e67e22; }
        .stat-confirmed .broj { color: #27ae60; }
        .stat-sobe      .broj { color: #2980b9; }
        .stat-prihod    .broj { color: #8e44ad; }
        h2 { margin-top: 0; }
        h3 { margin-top: 24px; border-bottom: 1px solid #ddd; padding-bottom: 6px; }
        table { width: 100%; border-collapse: collapse; background: #fff; }
        th, td { padding: 8px 12px; text-align: left; border-bottom: 1px solid #eee; font-size: 14px; }
        th { background: #f0f0f0; }
        .btn { padding: 5px 12px; border: none; border-radius: 3px; cursor: pointer; font-size: 13px; }
        .btn-potvrdi { background: #27ae60; color: #fff; }
        .btn-odbij   { background: #e74c3c; color: #fff; }
        .poruka { color: green; font-weight: bold; margin-bottom: 12px; }
        .greska { color: red;   font-weight: bold; margin-bottom: 12px; }
        .sekcija { background: #fff; border: 1px solid #ddd; border-radius: 6px; padding: 16px; margin-bottom: 20px; }
    </style>
</head>
<body>
<%@ include file="nav.jsp" %>
<div class="content">
    <h2>Dashboard</h2>

    <c:if test="${not empty poruka}"><p class="poruka">${poruka}</p></c:if>
    <c:if test="${not empty greska}"><p class="greska">${greska}</p></c:if>

    <%-- Stats kartice --%>
    <div class="stats">
        <div class="stat-card stat-pending">
            <div class="opis">Na čekanju (PENDING)</div>
            <div class="broj">${dashboard.pendingCount}</div>
        </div>
        <div class="stat-card stat-confirmed">
            <div class="opis">Aktivne (CONFIRMED)</div>
            <div class="broj">${dashboard.confirmedCount}</div>
        </div>
        <div class="stat-card stat-prihod">
            <div class="opis">Prihod ovog meseca (RSD)</div>
            <div class="broj">${dashboard.prihodMeseca}</div>
        </div>
    </div>

    <%-- Rezervacije na cekanju --%>
    <div class="sekcija">
        <h3>Rezervacije na čekanju</h3>
        <c:choose>
            <c:when test="${empty dashboard.pendingRezervacije}">
                <p>Nema rezervacija na čekanju.</p>
            </c:when>
            <c:otherwise>
                <table>
                    <tr><th>ID</th><th>Korisnik</th><th>Soba</th><th>Od</th><th>Do</th><th>Cena</th><th>Akcija</th></tr>
                    <c:forEach var="r" items="${dashboard.pendingRezervacije}">
                        <tr>
                            <td>${r.id}</td>
                            <td>${r.korisnikIme} ${r.korisnikPrezime}<br><small>${r.korisnikEmail}</small></td>
                            <td>${r.sobaBrojSobe}</td>
                            <td>${r.datumOd}</td>
                            <td>${r.datumDo}</td>
                            <td>${r.ukupnaCena} RSD</td>
                            <td>
                                <form method="post" action="${pageContext.request.contextPath}/admin/rezervacije/${r.id}/potvrdi" style="display:inline;">
                                    <button type="submit" class="btn btn-potvrdi">Potvrdi</button>
                                </form>
                                <form method="post" action="${pageContext.request.contextPath}/admin/rezervacije/${r.id}/odbij" style="display:inline;">
                                    <button type="submit" class="btn btn-odbij">Odbij</button>
                                </form>
                            </td>
                        </tr>
                    </c:forEach>
                </table>
            </c:otherwise>
        </c:choose>
    </div>

    <%-- Nedavne aktivnosti --%>
    <div class="sekcija">
        <h3>Nedavnih 5 rezervacija</h3>
        <c:choose>
            <c:when test="${empty dashboard.nedavneRezervacije}">
                <p>Nema rezervacija.</p>
            </c:when>
            <c:otherwise>
                <table>
                    <tr><th>ID</th><th>Korisnik</th><th>Soba</th><th>Od</th><th>Do</th><th>Status</th></tr>
                    <c:forEach var="r" items="${dashboard.nedavneRezervacije}">
                        <tr>
                            <td>${r.id}</td>
                            <td>${r.korisnikIme} ${r.korisnikPrezime}</td>
                            <td>${r.sobaBrojSobe}</td>
                            <td>${r.datumOd}</td>
                            <td>${r.datumDo}</td>
                            <td>${r.status}</td>
                        </tr>
                    </c:forEach>
                </table>
            </c:otherwise>
        </c:choose>
    </div>

    <%-- Poslednje poruke --%>
    <div class="sekcija">
        <h3>Nedavnih 5 poruka</h3>
        <c:choose>
            <c:when test="${empty dashboard.nedavnePoruke}">
                <p>Nema poruka.</p>
            </c:when>
            <c:otherwise>
                <table>
                    <tr><th>Korisnik</th><th>Poruka</th><th>Vreme</th></tr>
                    <c:forEach var="p" items="${dashboard.nedavnePoruke}">
                        <tr>
                            <td>${p.korisnikIme} ${p.korisnikPrezime}<br><small>${p.korisnikEmail}</small></td>
                            <td>${p.tekst}</td>
                            <td>${p.vreme}</td>
                        </tr>
                    </c:forEach>
                </table>
            </c:otherwise>
        </c:choose>
    </div>

</div>
</body>
</html>
