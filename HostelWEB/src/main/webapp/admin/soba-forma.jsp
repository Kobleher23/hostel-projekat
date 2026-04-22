<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin - <c:choose><c:when test="${editMode}">Izmena sobe</c:when><c:otherwise>Nova soba</c:otherwise></c:choose></title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; padding: 0; background: #f5f5f5; }
        .content { padding: 20px; }
        .forma { background: #fff; border: 1px solid #ddd; border-radius: 6px; padding: 24px; max-width: 600px; }
        label { display: block; margin-top: 12px; font-weight: bold; font-size: 14px; }
        input[type=text], input[type=number], textarea, select {
            width: 100%; padding: 8px; margin-top: 4px; box-sizing: border-box;
            border: 1px solid #ccc; border-radius: 3px; font-size: 14px;
        }
        .amenity-lista { margin-top: 6px; display: flex; flex-wrap: wrap; gap: 10px; }
        .amenity-lista label { font-weight: normal; display: flex; align-items: center; gap: 4px; margin-top: 0; }
        .greska-polje { color: red; font-size: 12px; }
        button[type=submit] { margin-top: 16px; padding: 9px 20px; background: #2980b9; color: #fff; border: none; border-radius: 3px; font-size: 14px; cursor: pointer; }
        .nazad { display: inline-block; margin-bottom: 12px; color: #06c; }
    </style>
</head>
<body>
<%@ include file="nav.jsp" %>
<div class="content">
    <a class="nazad" href="${pageContext.request.contextPath}/admin/sobe">&larr; Nazad na sobe</a>
    <h2><c:choose><c:when test="${editMode}">Izmena sobe</c:when><c:otherwise>Nova soba</c:otherwise></c:choose></h2>

    <div class="forma">
        <c:choose>
            <c:when test="${editMode}">
                <c:set var="akcija" value="${pageContext.request.contextPath}/admin/sobe/${sobaId}/izmeni"/>
            </c:when>
            <c:otherwise>
                <c:set var="akcija" value="${pageContext.request.contextPath}/admin/sobe/nova"/>
            </c:otherwise>
        </c:choose>

        <form method="post" action="${akcija}">

            <label>Broj sobe</label>
            <input type="text" name="brojSobe" value="${forma.brojSobe}">
            <c:if test="${not empty forma_errors}"><span class="greska-polje"></span></c:if>

            <label>Kapacitet</label>
            <input type="number" name="kapacitet" value="${forma.kapacitet}" min="1">

            <label>Cena po noći (RSD)</label>
            <input type="number" name="cenaPoNoci" value="${forma.cenaPoNoci}" step="0.01" min="0.01">

            <label>Opis</label>
            <textarea name="opis" rows="3">${forma.opis}</textarea>

            <label>Status</label>
            <select name="status">
                <option value="AVAILABLE"   ${forma.status == 'AVAILABLE'   ? 'selected' : ''}>AVAILABLE</option>
                <option value="OCCUPIED"    ${forma.status == 'OCCUPIED'    ? 'selected' : ''}>OCCUPIED</option>
                <option value="MAINTENANCE" ${forma.status == 'MAINTENANCE' ? 'selected' : ''}>MAINTENANCE</option>
            </select>

            <label>Tip sobe</label>
            <select name="tipSobeId">
                <option value="0">-- Izaberi tip --</option>
                <c:forEach var="tip" items="${tipovi}">
                    <option value="${tip.id}" ${forma.tipSobeId == tip.id ? 'selected' : ''}>${tip.naziv}</option>
                </c:forEach>
            </select>

            <label>Amenities</label>
            <div class="amenity-lista">
                <c:forEach var="amenity" items="${sviAmenities}">
                    <c:set var="jeOdabran" value="false"/>
                    <c:forEach var="selId" items="${forma.amenityIds}">
                        <c:if test="${amenity.id == selId}">
                            <c:set var="jeOdabran" value="true"/>
                        </c:if>
                    </c:forEach>
                    <label>
                        <input type="checkbox" name="amenityIds" value="${amenity.id}"
                               <c:if test="${jeOdabran}">checked</c:if>>
                        ${amenity.naziv}
                    </label>
                </c:forEach>
            </div>

            <button type="submit">
                <c:choose><c:when test="${editMode}">Sačuvaj izmene</c:when><c:otherwise>Dodaj sobu</c:otherwise></c:choose>
            </button>
        </form>
    </div>
</div>
</body>
</html>
