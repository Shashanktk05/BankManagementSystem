<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Register</title>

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
	width: 420px;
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

input, select {
	width: 100%;
	padding: 12px;
	margin-top: 10px;
	border: 1px solid #ccc;
	border-radius: 5px;
	font-size: 15px;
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
	font-size: 16px;
}

button:hover {
	background: #1a252f;
}

.message {
	color: red;
	text-align: center;
	margin-bottom: 10px;
}

.login-link {
	text-align: center;
	margin-top: 15px;
}
</style>

</head>
<body>

	<div class="container">

		<h2>Bank Registration</h2>

		<%
		String message = (String) request.getAttribute("message");
		if (message != null) {
		%>

		<p class="message"><%=message%></p>

		<%
		}
		%>

		<form action="register" method="post">

			<input type="text" name="fullName" placeholder="Full Name"
				required>

			<input type="email" name="email" placeholder="Email" required>

			<input type="text" name="phone" placeholder="Phone Number"
				required>

			<select name="accountType" required>

				<option value="">Select Account Type</option>
				<option value="SAVINGS">Savings</option>
				<option value="CURRENT">Current</option>

			</select>

			<input type="password" name="password" placeholder="Password"
				required>

			<input type="password" name="confirmPassword"
				placeholder="Confirm Password" required>

			<button type="submit">Register</button>

		</form>

		<div class="login-link">
			Already have an account?
			<a href="login.jsp">Login</a>
		</div>

	</div>

</body>
</html>