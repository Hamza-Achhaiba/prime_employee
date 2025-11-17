<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Entrée - Calcul Prime</title>
</head>
<body style="text-align: center;">
    <h1>Saisissez ID Employé</h1>

    <c:if test="${not empty error}">
        <p style="color: red;">${error}</p>
    </c:if>

    <form action="${pageContext.request.contextPath}/prime" method="post">
        <label for="idEmp">ID Employé:</label>
        <input type="number" id="idEmp" name="idEmp"  required />
        <button type="submit">Calculer</button>
    </form>

    <p><a href="${pageContext.request.contextPath}/index.jsp">Accueil</a></p>
</body>
</html>