<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Admin - Statistika</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 0; background: #f5f5f5; }
        .content { padding: 20px; }
        .grid { display: flex; flex-wrap: wrap; gap: 16px; margin-bottom: 24px; }
        .box { background: #fff; border: 1px solid #ddd; border-radius: 6px; padding: 16px 24px; min-width: 200px; }
        .box .broj { font-size: 28px; font-weight: bold; margin: 4px 0; }
        .box .opis { font-size: 13px; color: #666; }
        table { width: 100%; border-collapse: collapse; background: #fff; }
        th, td { padding: 8px 12px; border-bottom: 1px solid #eee; font-size: 14px; }
        th { background: #f0f0f0; }
        h3 { border-bottom: 1px solid #ddd; padding-bottom: 6px; }
    </style>
</head>
<body>
<%@ include file="nav.jsp" %>
<div class="content">
    <h2>Statistika</h2>

    <div class="grid">
        <div class="box">
            <div class="opis">Ukupno rezervacija</div>
            <div class="broj">${stat.ukupnoRezervacija}</div>
        </div>
        <div class="box">
            <div class="opis">Ukupno korisnika</div>
            <div class="broj">${stat.ukupnoKorisnika}</div>
        </div>
        <div class="box">
            <div class="opis">Ukupno soba</div>
            <div class="broj">${stat.ukupnoSoba}</div>
        </div>
        <div class="box">
            <div class="opis">Prihod ovog meseca (RSD)</div>
            <div class="broj">${stat.prihodMeseca}</div>
        </div>
        <div class="box">
            <div class="opis">Ukupan prihod (RSD)</div>
            <div class="broj">${stat.ukupanPrihod}</div>
        </div>
    </div>

    <h3>Rezervacije po statusu</h3>
    <table style="max-width:400px;">
        <tr><th>Status</th><th>Broj</th></tr>
        <tr><td>PENDING</td>   <td>${stat.pendingCount}</td></tr>
        <tr><td>CONFIRMED</td> <td>${stat.confirmedCount}</td></tr>
        <tr><td>OTKAZANA</td>  <td>${stat.cancelledCount}</td></tr>
        <tr><td>COMPLETED</td> <td>${stat.completedCount}</td></tr>
    </table>
</div>
</body>
</html>
