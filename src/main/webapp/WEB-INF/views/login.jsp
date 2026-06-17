<%-- 
    Document   : login
    Created on : Jun 11, 2026, 9:51:46 PM
    Author     : ThinkPad
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Login</title>
    </head>
    <body>
        <h1>Prijava na sistem</h1>
        
    <c:if test="${not empty error}">
        <p style="color:red">${error}</p>
    </c:if>
    
    <form action="${pageContext.request.contextPath}/login" method="post">
        <label>Username:</label>
        <input type="text" name="username">
        <button type="submit">Login</button>
    </form>
        
    </body>
</html>
