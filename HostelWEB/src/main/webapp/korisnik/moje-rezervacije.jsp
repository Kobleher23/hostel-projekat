<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<%@ taglib prefix="sec" uri="http://www.springframework.org/security/tags"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Moje rezervacije</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; padding: 20px; background: #f5f5f5; }
        header { display: flex; justify-content: space-between; align-items: center; margin-bottom: 24px; }
        h1 { margin: 0; }
        .nav-links a { color: #06c; text-decoration: none; margin-left: 12px; }
        .nav-links a:hover { text-decoration: underline; }

        .poruka { color: green; font-weight: bold; margin-bottom: 16px; }
        .greska { color: red;   font-weight: bold; margin-bottom: 16px; }
        .nema   { color: #888; font-size: 15px; margin-top: 20px; }

        .rezervacije-lista { display: flex; flex-direction: column; gap: 20px; max-width: 680px; }

        .kartica {
            background: #fff;
            border: 1px solid #ddd;
            border-radius: 6px;
            padding: 20px;
        }
        .kartica h3 { margin: 0 0 10px 0; font-size: 17px; }
        .kartica p  { margin: 4px 0; font-size: 14px; color: #333; }

        .recenzija-forma { margin-top: 16px; border-top: 1px solid #eee; padding-top: 14px; }
        .recenzija-forma h4 { margin: 0 0 10px 0; font-size: 15px; }

        .zvezde { display: flex; gap: 6px; margin-bottom: 10px; }
        .zvezde input[type="radio"] { display: none; }
        .zvezde label {
            font-size: 28px;
            color: #ccc;
            cursor: pointer;
            transition: color 0.15s;
        }
        .zvezde input[type="radio"]:checked ~ label,
        .zvezde label:hover,
        .zvezde label:hover ~ label { color: #ccc; }
        .zvezde input[type="radio"]:checked + label,
        .zvezde label:hover { color: #f5a623; }

        /* forward-fill trick: hover all labels up to hovered one */
        .zvezde { direction: rtl; }
        .zvezde label:hover,
        .zvezde label:hover ~ label { color: #f5a623; }
        .zvezde input[type="radio"]:checked ~ label { color: #ccc; }
        .zvezde input[type="radio"]:checked + label,
        .zvezde input[type="radio"]:checked + label ~ label { color: #f5a623; }

        .recenzija-forma textarea {
            width: 100%;
            height: 80px;
            border: 1px solid #ccc;
            border-radius: 4px;
            padding: 8px;
            font-size: 13px;
            resize: vertical;
            box-sizing: border-box;
        }
        .btn-posalji {
            margin-top: 8px;
            padding: 8px 18px;
            background: #06c;
            color: #fff;
            border: none;
            border-radius: 4px;
            font-size: 13px;
            cursor: pointer;
        }
        .btn-posalji:hover { background: #0055aa; }

        .ostavljena {
            margin-top: 14px;
            border-top: 1px solid #eee;
            padding-top: 12px;
            color: #2a7a2a;
            font-size: 14px;
            font-weight: bold;
        }
    </style>
</head>
<body>

<header>
    <h1>Moje rezervacije</h1>
    <span class="nav-links">
        Prijavljeni ste kao: <strong><sec:authentication property="name"/></strong>
        &nbsp;|&nbsp;
        <a href="${pageContext.request.contextPath}/korisnik/sobe">Sobe</a>
        &nbsp;|&nbsp;
        <a href="${pageContext.request.contextPath}/korisnik/poruke">Poruke</a>
        &nbsp;|&nbsp;
        <a href="${pageContext.request.contextPath}/logout">Odjavi se</a>
    </span>
</header>

<c:if test="${not empty poruka}"><p class="poruka">${poruka}</p></c:if>
<c:if test="${not empty greska}"><p class="greska">${greska}</p></c:if>

<c:choose>
    <c:when test="${empty rezervacije}">
        <p class="nema">Nemate aktivnih potvrđenih rezervacija.</p>
    </c:when>
    <c:otherwise>
        <div class="rezervacije-lista">
            <c:forEach var="rez" items="${rezervacije}">
                <div class="kartica">
                    <h3>Soba ${rez.sobaBrojSobe}</h3>
                    <p><strong>Datum dolaska:</strong> ${rez.datumOd}</p>
                    <p><strong>Datum odlaska:</strong> ${rez.datumDo}</p>
                    <p><strong>Ukupna cena:</strong> ${rez.ukupnaCena} RSD</p>
                    <p><strong>Status:</strong> &#10003; Potvrđena</p>

                    <c:choose>
                        <c:when test="${rez.imaRecenziju}">
                            <div class="ostavljena">&#10003; Recenzija je već ostavljena za ovu sobu.</div>
                        </c:when>
                        <c:otherwise>
                            <div class="recenzija-forma">
                                <h4>Ostavite recenziju</h4>
                                <form method="post" action="${pageContext.request.contextPath}/korisnik/recenzija">
                                    <input type="hidden" name="rezervacijaId" value="${rez.id}">

                                    <div class="zvezde">
                                        <input type="radio" name="ocena" id="ocena5_${rez.id}" value="5">
                                        <label for="ocena5_${rez.id}" title="5 zvezda">&#9733;</label>
                                        <input type="radio" name="ocena" id="ocena4_${rez.id}" value="4">
                                        <label for="ocena4_${rez.id}" title="4 zvezde">&#9733;</label>
                                        <input type="radio" name="ocena" id="ocena3_${rez.id}" value="3">
                                        <label for="ocena3_${rez.id}" title="3 zvezde">&#9733;</label>
                                        <input type="radio" name="ocena" id="ocena2_${rez.id}" value="2">
                                        <label for="ocena2_${rez.id}" title="2 zvezde">&#9733;</label>
                                        <input type="radio" name="ocena" id="ocena1_${rez.id}" value="1">
                                        <label for="ocena1_${rez.id}" title="1 zvezda">&#9733;</label>
                                    </div>

                                    <textarea name="komentar" placeholder="Napišite komentar (opciono)..."></textarea>
                                    <br>
                                    <button type="submit" class="btn-posalji">Pošalji recenziju</button>
                                </form>
                            </div>
                        </c:otherwise>
                    </c:choose>
                </div>
            </c:forEach>
        </div>
    </c:otherwise>
</c:choose>

</body>
</html>
