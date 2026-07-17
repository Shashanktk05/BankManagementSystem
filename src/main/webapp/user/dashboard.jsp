<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="com.bank.dto.UserDTO"%>
<%@ page import="com.bank.dto.AccountDTO"%>

<%
UserDTO user = (UserDTO) session.getAttribute("user");

if (user == null) {
	response.sendRedirect("../login.jsp");
	return;
}

AccountDTO account = (AccountDTO) request.getAttribute("account");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>User Dashboard</title>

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

.header {
	background: #2c3e50;
	color: white;
	padding: 20px;
	text-align: center;
}

.container {
	width: 80%;
	margin: 30px auto;
}

.card {
	background: white;
	padding: 25px;
	border-radius: 10px;
	box-shadow: 0px 0px 10px rgba(0, 0, 0, .2);
	margin-bottom: 20px;
}

.card h2 {
	margin-bottom: 15px;
	color: #2c3e50;
}

.card p {
	font-size: 18px;
	margin: 10px 0;
}

.buttons {
	display: grid;
	grid-template-columns: repeat(3, 1fr);
	gap: 20px;
}

.btn {
	text-decoration: none;
	background: #2c3e50;
	color: white;
	padding: 15px;
	text-align: center;
	border-radius: 8px;
	font-size: 17px;
}

.btn:hover {
	background: #1b2838;
}
</style>

</head>

<body>

	<div class="header">

		<h1>
			Welcome
			<%=user.getFullName()%></h1>

	</div>

	<div class="container">

		<div class="card">

			<h2>Account Details</h2>

			<p>
				<strong>Account Number :</strong>
				<%=account.getAccountNumber()%></p>

			<p>
				<strong>Account Type :</strong>
				<%=account.getAccountType()%></p>

			<p>
				<strong>Available Balance :</strong> ₹
				<%=account.getBalance()%></p>

			<p>
				<strong>Status :</strong>
				<%=account.getStatus()%></p>

		</div>

		<div class="buttons">

			<a href="${pageContext.request.contextPath}/user/deposit.jsp"
				class="btn">Deposit</a> <a
				href="${pageContext.request.contextPath}/user/withdraw.jsp"
				class="btn">Withdraw</a> <a
				href="${pageContext.request.contextPath}/user/transfer.jsp"
				class="btn">Transfer</a> <a
				href="${pageContext.request.contextPath}/transactionHistory"
				class="btn"> Transaction History </a> <a
				href="${pageContext.request.contextPath}/profile" class="btn">
				Profile </a>
				<a href="${pageContext.request.contextPath}/logout" class="btn">Logout</a>
		</div>

	</div>

</body>
</html>