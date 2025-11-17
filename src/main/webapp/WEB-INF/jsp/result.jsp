<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %> 
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Résultat Calcul Prime</title>
</head>
<body style="text-align: center;">
    <h1>Résultat du Calcul de Prime</h1>

    <c:choose>
        <c:when test="${not empty error}">
            <p style="color: red;">${error}</p>
        </c:when>
        <c:otherwise>
            <!-- Nom complet -->
            <p>Nom complet: 
                <c:choose>
                    <c:when test="${not empty fullName}">${fullName}</c:when>
                    <c:otherwise><c:out value="${employee.prenom}"/> <c:out value="${employee.nom}"/></c:otherwise>
                </c:choose>
            </p>

            <!-- Salaire de base -->
            <p>Salaire de base: 
                <fmt:formatNumber value="${employee.salaire}" type="number" minFractionDigits="2" maxFractionDigits="2"/>
                DH
            </p>

            <!-- Salaire final -->
            <p><strong>Salaire final: 
                <fmt:formatNumber value="${finalSalary}" type="number" minFractionDigits="2" maxFractionDigits="2"/>
                DH
            </strong></p>
        </c:otherwise>
    </c:choose>

    <a href="${pageContext.request.contextPath}/index.jsp">Retour</a>
</body>
</html>