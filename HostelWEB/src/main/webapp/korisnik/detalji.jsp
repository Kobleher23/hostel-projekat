<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Soba ${soba.brojSobe} - Detalji</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; padding: 20px; background: #f5f5f5; }
        .wrapper { max-width: 860px; margin: 0 auto; background: #fff; padding: 24px; border: 1px solid #ddd; border-radius: 6px; }
        h2 { margin-top: 0; }
        .hero-slika {
            width: 100%; max-height: 360px;
            object-fit: cover; border-radius: 6px;
            margin-bottom: 22px; display: block;
        }
        .info p { margin: 6px 0; font-size: 15px; }
        hr { border: none; border-top: 1px solid #eee; margin: 20px 0; }
        .poruka { color: green; font-weight: bold; margin-bottom: 12px; }
        .greska { color: red;   font-weight: bold; margin-bottom: 12px; }
        .nazad  { display: inline-block; margin-bottom: 16px; color: #06c; text-decoration: none; }

        /* calendars grid — side by side, wrap */
        .kalendari { display: flex; flex-wrap: wrap; gap: 32px; margin-top: 14px; }

        table.kal { border-collapse: collapse; }
        table.kal caption { font-weight: bold; font-size: 14px; margin-bottom: 6px; text-align: left; }
        table.kal th {
            width: 38px; text-align: center; padding: 4px 0;
            font-size: 12px; color: #666;
        }
        table.kal td {
            width: 38px; height: 34px; text-align: center;
            font-size: 13px; border-radius: 4px;
        }
        table.kal td a {
            display: block; width: 100%; height: 100%;
            line-height: 34px; color: #06c; text-decoration: none;
            border-radius: 4px;
        }
        table.kal td a:hover { background: #e0f0ff; }

        td.kal-zauzeto  { background: #f8d7da; color: #aaa; }
        td.kal-prosao   { color: #ccc; }
        td.kal-pocetak  { background: #0066cc; color: #fff; font-weight: bold; border-radius: 4px 0 0 4px; }
        td.kal-kraj     { background: #0066cc; color: #fff; font-weight: bold; border-radius: 0 4px 4px 0; }
        td.kal-izabrano { background: #cce5ff; }
        td.kal-pre-pocetka { color: #bbb; }

        .legenda { margin-top: 14px; font-size: 12px; color: #555; display: flex; gap: 16px; flex-wrap: wrap; }
        .legenda span { display: flex; align-items: center; gap: 5px; }
        .dot { display: inline-block; width: 13px; height: 13px; border-radius: 2px; }
        .dot-slobodan { background: #e0f0ff; border: 1px solid #06c; }
        .dot-zauzeto  { background: #f8d7da; border: 1px solid #ccc; }
        .dot-izabrano { background: #0066cc; }

        .info-odabira { margin-top: 10px; font-size: 14px; }
        .reset { color: #c00; font-size: 13px; margin-left: 8px; text-decoration: none; }

        .cena-box { background: #f9f9f9; border: 1px solid #ddd; padding: 12px; margin-top: 16px; border-radius: 4px; }
        .btn-potvrdi { margin-top: 10px; padding: 9px 20px; background: #06c; color: #fff; border: none; border-radius: 4px; font-size: 14px; cursor: pointer; }
    </style>
</head>
<body>
<div class="wrapper">

    <div style="display:flex; justify-content:space-between; align-items:center; margin-bottom:16px;">
        <a class="nazad" style="margin-bottom:0;" href="${pageContext.request.contextPath}/korisnik/sobe">&larr; Nazad na sobe</a>
        <span style="font-size:14px;">
            <a href="${pageContext.request.contextPath}/korisnik/rezervacije" style="color:#06c; text-decoration:none;">Moje rezervacije</a>
            &nbsp;|&nbsp;
            <a href="${pageContext.request.contextPath}/korisnik/poruke" style="color:#06c; text-decoration:none;">Poruke</a>
            &nbsp;|&nbsp;
            <a href="${pageContext.request.contextPath}/logout" style="color:#06c; text-decoration:none;">Odjavi se</a>
        </span>
    </div>

    <c:if test="${not empty poruka}"><p class="poruka">${poruka}</p></c:if>
    <c:if test="${not empty greska}"><p class="greska">${greska}</p></c:if>

    <h2>Soba ${soba.brojSobe}</h2>

    <img class="hero-slika"
         src="${pageContext.request.contextPath}/images/soba${soba.brojSobe}.jpg"
         alt="Soba ${soba.brojSobe}"
         onerror="this.style.display='none'">

    <div class="info">
        <p><strong>Tip:</strong> ${soba.tipSobeNaziv}</p>
        <p><strong>Kapacitet:</strong> ${soba.kapacitet} osoba</p>
        <p><strong>Cena po noći:</strong> ${soba.cenaPoNoci} RSD</p>
        <c:if test="${not empty soba.opis}">
            <p><strong>Opis:</strong> ${soba.opis}</p>
        </c:if>
        <c:if test="${not empty soba.amenityNazivi}">
            <p><strong>Sadržaj:</strong>
                <c:forEach var="a" items="${soba.amenityNazivi}" varStatus="st">
                    ${a}<c:if test="${!st.last}">, </c:if>
                </c:forEach>
            </p>
        </c:if>
    </div>

    <c:choose>
        <c:when test="${soba.status == 'MAINTENANCE'}">
            <hr>
            <p style="color:orange;font-weight:bold;">Ova soba je trenutno van upotrebe i ne može se rezervisati.</p>
        </c:when>
        <c:otherwise>
            <hr>
            <h3>Izaberite period rezervacije</h3>

            <div class="info-odabira">
                <c:choose>
                    <c:when test="${empty datumOdStr}">
                        Kliknite na željeni <strong>datum dolaska</strong>:
                    </c:when>
                    <c:when test="${empty datumDoStr}">
                        Datum dolaska: <strong>${datumOdStr}</strong>
                        <a class="reset" href="${pageContext.request.contextPath}/korisnik/sobe/${soba.id}">&#10007; Poništi</a>
                        &nbsp;&mdash;&nbsp; Sada kliknite na <strong>datum odlaska</strong>:
                    </c:when>
                    <c:otherwise>
                        Datum dolaska: <strong>${datumOdStr}</strong>
                        &rarr; Datum odlaska: <strong>${datumDoStr}</strong>
                        <a class="reset" href="${pageContext.request.contextPath}/korisnik/sobe/${soba.id}">&#10007; Poništi</a>
                    </c:otherwise>
                </c:choose>
            </div>

            <c:if test="${not empty greskaDatum}">
                <p class="greska">${greskaDatum}</p>
            </c:if>

            <div class="kalendari" id="kalendar">
                <c:forEach var="mesec" items="${kalendarMeseci}">
                    <table class="kal">
                        <caption>${mesec.naziv}</caption>
                        <tr>
                            <th>Pon</th><th>Uto</th><th>Sre</th>
                            <th>Čet</th><th>Pet</th><th>Sub</th><th>Ned</th>
                        </tr>
                        <c:forEach var="nedelja" items="${mesec.nedeljni}">
                            <tr>
                                <c:forEach var="dan" items="${nedelja}">
                                    <c:choose>
                                        <c:when test="${dan == null}">
                                            <td></td>
                                        </c:when>
                                        <c:when test="${dan.zauzet}">
                                            <td class="kal-zauzeto" title="Zauzeto">${dan.dayNum}</td>
                                        </c:when>
                                        <c:when test="${dan.prosao}">
                                            <td class="kal-prosao">${dan.dayNum}</td>
                                        </c:when>
                                        <c:when test="${dan.pocetak}">
                                            <td class="kal-pocetak">${dan.dayNum}</td>
                                        </c:when>
                                        <c:when test="${dan.kraj}">
                                            <td class="kal-kraj">${dan.dayNum}</td>
                                        </c:when>
                                        <c:when test="${dan.izabrano}">
                                            <td class="kal-izabrano">${dan.dayNum}</td>
                                        </c:when>
                                        <c:otherwise>
                                            <c:choose>
                                                <c:when test="${not empty datumOdStr and empty datumDoStr and not (dan.datum gt datumOdStr)}">
                                                    <td class="kal-pre-pocetka">${dan.dayNum}</td>
                                                </c:when>
                                                <c:when test="${not empty datumOdStr and empty datumDoStr}">
                                                    <td>
                                                        <a href="${pageContext.request.contextPath}/korisnik/sobe/${soba.id}?datumOd=${datumOdStr}&amp;datumDo=${dan.datum}#kalendar">${dan.dayNum}</a>
                                                    </td>
                                                </c:when>
                                                <c:otherwise>
                                                    <td>
                                                        <a href="${pageContext.request.contextPath}/korisnik/sobe/${soba.id}?datumOd=${dan.datum}#kalendar">${dan.dayNum}</a>
                                                    </td>
                                                </c:otherwise>
                                            </c:choose>
                                        </c:otherwise>
                                    </c:choose>
                                </c:forEach>
                            </tr>
                        </c:forEach>
                    </table>
                </c:forEach>
            </div>

            <div class="legenda">
                <span><span class="dot dot-slobodan"></span> Slobodan</span>
                <span><span class="dot dot-zauzeto"></span> Zauzeto</span>
                <span><span class="dot dot-izabrano"></span> Izabrani period</span>
            </div>

            <c:if test="${not empty ukupnaCena}">
                <div class="cena-box">
                    <p><strong>Broj noći:</strong> ${brNoci}</p>
                    <p><strong>Cena po noći:</strong> ${soba.cenaPoNoci} RSD</p>
                    <p><strong>Ukupna cena:</strong> ${ukupnaCena} RSD</p>
                </div>
                <form method="post" action="${pageContext.request.contextPath}/korisnik/rezervacije">
                    <input type="hidden" name="sobaId"  value="${soba.id}">
                    <input type="hidden" name="datumOd" value="${datumOdStr}">
                    <input type="hidden" name="datumDo" value="${datumDoStr}">
                    <button type="submit" class="btn-potvrdi">Potvrdi rezervaciju</button>
                </form>
            </c:if>

        </c:otherwise>
    </c:choose>

</div>
</body>
</html>
