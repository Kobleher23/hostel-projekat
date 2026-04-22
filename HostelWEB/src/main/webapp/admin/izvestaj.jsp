<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Mesečni izveštaj</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; background: #f5f6fa; }
        .container {
            max-width: 480px;
            margin: 50px auto;
            background: #fff;
            padding: 35px 40px;
            border-radius: 8px;
            box-shadow: 0 2px 10px rgba(0,0,0,0.1);
        }
        h2 { color: #2c3e50; margin-bottom: 8px; }
        .subtitle { color: #7f8c8d; font-size: 13px; margin-bottom: 28px; }
        label { display: block; margin-bottom: 6px; font-weight: bold; color: #444; font-size: 14px; }
        select {
            width: 100%; padding: 9px 12px; margin-bottom: 20px;
            border: 1px solid #ccc; border-radius: 5px;
            font-size: 14px; background: #fafafa;
        }
        select:focus { outline: none; border-color: #2c3e50; }
        .btn {
            display: block; width: 100%;
            background: #2c3e50; color: #fff;
            padding: 11px; border: none; border-radius: 5px;
            font-size: 15px; cursor: pointer; margin-top: 5px;
        }
        .btn:hover { background: #34495e; }
        .info {
            margin-top: 20px; padding: 12px 15px;
            background: #eaf4fb; border-left: 4px solid #3498db;
            border-radius: 4px; font-size: 13px; color: #2c3e50;
        }
    </style>
</head>
<body>
<%@ include file="nav.jsp" %>

<div class="container">
    <h2>Mesečni finansijski izveštaj</h2>
    <p class="subtitle">Generiši PDF sa svim potvrđenim rezervacijama za odabrani mesec.</p>

    <form action="${pageContext.request.contextPath}/admin/izvestaj/pdf" method="get">
        <label for="mesec">Mesec:</label>
        <select name="mesec" id="mesec">
            <option value="1"  ${trenutniMesec == 1  ? 'selected' : ''}>Januar</option>
            <option value="2"  ${trenutniMesec == 2  ? 'selected' : ''}>Februar</option>
            <option value="3"  ${trenutniMesec == 3  ? 'selected' : ''}>Mart</option>
            <option value="4"  ${trenutniMesec == 4  ? 'selected' : ''}>April</option>
            <option value="5"  ${trenutniMesec == 5  ? 'selected' : ''}>Maj</option>
            <option value="6"  ${trenutniMesec == 6  ? 'selected' : ''}>Juni</option>
            <option value="7"  ${trenutniMesec == 7  ? 'selected' : ''}>Juli</option>
            <option value="8"  ${trenutniMesec == 8  ? 'selected' : ''}>Avgust</option>
            <option value="9"  ${trenutniMesec == 9  ? 'selected' : ''}>Septembar</option>
            <option value="10" ${trenutniMesec == 10 ? 'selected' : ''}>Oktobar</option>
            <option value="11" ${trenutniMesec == 11 ? 'selected' : ''}>Novembar</option>
            <option value="12" ${trenutniMesec == 12 ? 'selected' : ''}>Decembar</option>
        </select>

        <label for="godina">Godina:</label>
        <select name="godina" id="godina">
            <c:forEach items="${godine}" var="g">
                <option value="${g}" ${g == trenutnaGodina ? 'selected' : ''}>${g}</option>
            </c:forEach>
        </select>

        <button type="submit" class="btn">&#8595; Preuzmi PDF izveštaj</button>
    </form>

    <div class="info">
        Izveštaj sadrži sve <strong>potvrđene</strong> rezervacije grupisane po sobi,
        sa ukupnim prihodom po sobi i ukupnim prihodom na kraju.
    </div>
</div>
</body>
</html>
