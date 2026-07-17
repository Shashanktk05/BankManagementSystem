<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="com.bank.dto.UserDTO"%>

<%
UserDTO user = (UserDTO) request.getAttribute("user");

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
<title>My Profile</title>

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
	width: 500px;
	margin: 40px auto;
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
	margin: 10px 0;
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
	margin-top: 10px;
}

button:hover {
	background: #1d2d44;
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

		<h2>My Profile</h2>

		<%
		if (message != null) {
		%>

		<p class="message"><%=message%></p>

		<%
		}
		%>

		<form action="${pageContext.request.contextPath}/updateProfile"
			method="post">

			<input type="hidden" name="userId" value="<%=user.getUserId()%>">

			<input type="text" name="fullName" value="<%=user.getFullName()%>"
				required> <input type="email" name="email"
				value="<%=user.getEmail()%>" readonly> <input type="text"
				name="phone" value="<%=user.getPhone()%>" required>

			<button type="submit">Update Profile</button>

		</form>

		<br>

		<form action="${pageContext.request.contextPath}/changePassword"
			method="post">

			<input type="hidden" name="userId" value="<%=user.getUserId()%>">

			<input type="password" name="password" placeholder="New Password"
				required>

			<button type="submit">Change Password</button>

		</form>

		<a href="${pageContext.request.contextPath}/dashboard" class="back">

			Back To Dashboard </a>

	</div>

</body>
</html>