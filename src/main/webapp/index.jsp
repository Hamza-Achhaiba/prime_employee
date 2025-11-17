<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Calcul Prime Employé</title>
</head>
<body>
	<h1>Saisissez ID Employé</h1>
	<form action="${pageContext.request.contextPath}/prime" method="post">
		<label for="idEmp">ID Employé:</label>
		<input type="number" id="idEmp" name="idEmp" value="1" required/>
		<button type="submit">Calculer</button>
	</form>
</body>
</html>