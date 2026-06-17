<%-- 
    Document   : tasks
    Created on : Jun 11, 2026, 10:09:58 PM
    Author     : ThinkPad
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Tasks</title>
    </head>
    <body>
        <h1>Tasks manager:</h1>
        <p>Logged: 
            <strong>${requestScope.user} | 
                <a href="${pageContext.request.contextPath}/logout">Logout</a>
            </strong>
        </p>

        <hr>

        <h2>Novi zadatak</h2>
        <form method="post" action="${pageContext.request.contextPath}/tasks">
            <input type="hidden" name="akcija" value="dodaj">
            <label>Naziv:<input type="text" name="naziv" required></label><br><br>
            <label>Opis: <textarea name="opis" rows="2" cols="30"></textarea></label><br><br>
            <button type="submit">Dodaj</button>
        </form>

        <hr>

        <h2>Spisak zadataka</h2>
        <table border="1" cellspacing="1" cellpadding="5">
            <thead>
                <tr>
                    <th>Naziv</th>
                    <th>Opis</th>
                    <th>Kreiran</th>
                    <th>Status</th>
                    <th>Akcije</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="t" items="${tasks}">
                    <tr>
                        <td>${t.naziv}</td>
                        <td>${t.opis}</td>
                        <td>${t.datumKreiranja}</td>
                        <td>${t.statusPrikaz}</td>
                        <td>
                            <a href="${pageContext.request.contextPath}/tasks/edit?id=${t.id}">Izmeni</a>

                            <form method="post" action="${pageContext.request.contextPath}/tasks" style="display:inline">
                                <input type="hidden" name="akcija" value="status">
                                <input type="hidden" name="id" value="${t.id}">
                                <button type="submit">Promeni status</button>
                            </form>

                            <form method="post" action="${pageContext.request.contextPath}/tasks" style="display:inline">
                                <input type="hidden" name="akcija" value="obrisi">
                                <input type="hidden" name="id" value="${t.id}">
                                <button type="submit">Obrisi</button>
                            </form>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty tasks}">
                    <tr><td colspan="5">Nemate nijedan zadatak.</td></tr>
                </c:if>

            </tbody>
        </table>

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
