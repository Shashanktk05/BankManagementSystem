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
<title>Fund Transfer</title>

<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
	font-family: Arial;
}

body {
	background: #f4f6f9;
}

.container {
	width: 420px;
	margin: 70px auto;
	background: white;
	padding: 30px;
	border-radius: 10px;
	box-shadow: 0 0 10px rgba(0, 0, 0, .2);
}

h2 {
	text-align: center;
	margin-bottom: 20px;
	color: #2c3e50;
}

input {
	width: 100%;
	padding: 12px;
	margin: 12px 0;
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
	background: #1b2838;
}

.message {
	text-align: center;
	color: red;
	margin-bottom: 15px;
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

		<h2>Fund Transfer</h2>

		<%
		if (message != null) {
		%>

		<p class="message"><%=message%></p>

		<%
		}
		%>

		<form action="${pageContext.request.contextPath}/transfer"
			method="post">

			<input type="text" name="receiverAccountNumber"
				placeholder="Receiver Account Number" required> <input
				type="number" name="amount" step="0.01" min="1"
				placeholder="Enter Amount" required>

			<button type="submit">Transfer</button>

		</form>

		<a href="${pageContext.request.contextPath}/dashboard" class="back">
			Back to Dashboard </a>

	</div>

</body>
</html>