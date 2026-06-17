<%-- 
    Document   : edit
    Created on : Jun 11, 2026, 10:43:58 PM
    Author     : ThinkPad
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Edit task</title>
    </head>
    <body>
        <h1>Izmena zadatka</h1>

        <form method="post" action="${pageContext.request.contextPath}/tasks/edit">
            <input type="hidden" name="id" value="${task.id}">

            <label>Naziv: <input type="text" name="naziv" value="${task.naziv}" required></label><br><br>
            <label>Opis: <textarea name="opis" rows="2" cols="30">${task.opis}</textarea></label><br><br>

            <button type="submit">Sacuvaj</button>
            <a href="${pageContext.request.contextPath}/tasks">Otkazi</a>
        </form>

        <hr>
        <h2>Korisnici sistema</h2>
        <table border="1" cellpadding="5">
            <thead>
                <tr>
                    <th>Korisnik</th>
                    <th>Status</th>
                </tr>
            </thead>
            <tbody>
            <c:forEach var="u" items="${applicationScope.allowedUsers}">
                <tr>
                    <td>${u}</td>
                    <td>
                <c:choose>
                    <c:when test="${applicationScope.onlineUsers.contains(u)}">
                        online
                    </c:when>
                    <c:otherwise>
                        offline
                    </c:otherwise>
                </c:choose>
                </td>
                </tr>
            </c:forEach>
        </tbody>
</body>
</html>
