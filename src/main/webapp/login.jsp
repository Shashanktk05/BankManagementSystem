<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Login</title>

<style>
* {
	margin: 0;
	padding: 0;
	box-sizing: border-box;
	font-family: Arial, sans-serif;
}

body {
	background: #f5f7fa;
	display: flex;
	justify-content: center;
	align-items: center;
	height: 100vh;
}

.container {
	width: 400px;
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
	margin-top: 15px;
	border: 1px solid #ccc;
	border-radius: 5px;
}

button {
	width: 100%;
	padding: 12px;
	margin-top: 20px;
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
	text-align: center;
	color: red;
	margin-bottom: 10px;
}

.register-link {
	text-align: center;
	margin-top: 15px;
}
</style>

</head>
<body>

	<div class="container">

		<h2>Bank Login</h2>

		<%
		String message = (String) request.getAttribute("message");
		if (message != null) {
		%>

		<p class="message"><%=message%></p>

		<%
		}
		%>

		<form action="login" method="post">

			<input type="email" name="email" placeholder="Enter Email" required>

			<input type="password" name="password" placeholder="Enter Password"
				required>

			<button type="submit">Login</button>

		</form>

		<div class="register-link">
			Don't have an account? <a href="register.jsp">Register</a>
		</div>

	</div>

</body>
</html>