<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="com.bank.dto.UserDTO"%>

<%
UserDTO user = (UserDTO) session.getAttribute("user");

if (user == null) {
	response.sendRedirect("../login.jsp");
	return;
}

String message = (String) request.getAttribute("message");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Deposit Money</title>

<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
	font-family: Arial, sans-serif;
}

body {
	background: #f4f6f9;
}

.container {
	width: 400px;
	margin: 80px auto;
	background: white;
	padding: 30px;
	border-radius: 10px;
	box-shadow: 0 0 10px rgba(0, 0, 0, 0.2);
}

h2 {
	text-align: center;
	margin-bottom: 20px;
	color: #2c3e50;
}

input {
	width: 100%;
	padding: 12px;
	margin: 15px 0;
	border: 1px solid #ccc;
	border-radius: 5px;
}

button {
	width: 100%;
	padding: 12px;
	background: #2c3e50;
	color: white;
	border: none;
	border-radius: 5px;
	cursor: pointer;
}

button:hover {
	background: #1a252f;
}

.message {
	color: green;
	text-align: center;
	margin-bottom: 10px;
}

.back {
	display: block;
	text-align: center;
	margin-top: 20px;
	text-decoration: none;
}
</style>

</head>

<body>

	<div class="container">

		<h2>Deposit Money</h2>

		<%
		if (message != null) {
		%>

		<p class="message"><%=message%></p>

		<%
		}
		%>

		<form action="../deposit" method="post">

			<input type="number" name="amount" step="0.01" min="1"
				placeholder="Enter Amount" required>

			<button type="submit">Deposit</button>

		</form>

<a href="${pageContext.request.contextPath}/dashboard" class="back">Back to Dashboard</a>
	</div>

</body>
</html>