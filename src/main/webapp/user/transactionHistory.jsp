<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="java.util.List"%>
<%@ page import="com.bank.dto.TransactionDTO"%>

<%
List<TransactionDTO> transactions = (List<TransactionDTO>) request.getAttribute("transactions");
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Transaction History</title>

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
	width: 95%;
	margin: 30px auto;
}

h2 {
	text-align: center;
	margin-bottom: 20px;
	color: #2c3e50;
}

table {
	width: 100%;
	border-collapse: collapse;
	background: white;
	box-shadow: 0 0 10px rgba(0, 0, 0, .2);
}

th {
	background: #2c3e50;
	color: white;
	padding: 12px;
}

td {
	padding: 12px;
	text-align: center;
	border-bottom: 1px solid #ddd;
}

tr:hover {
	background: #f5f5f5;
}

.back {
	display: inline-block;
	margin-top: 20px;
	text-decoration: none;
	background: #2c3e50;
	color: white;
	padding: 10px 20px;
	border-radius: 5px;
}
</style>

</head>

<body>

	<div class="container">

		<h2>Transaction History</h2>

		<form action="${pageContext.request.contextPath}/transactionHistory"
			method="get">

			<label>Transaction Type</label> <select name="type">
				<option value="ALL"
					<%="ALL".equals(request.getAttribute("type")) ? "selected" : ""%>>
					All</option>

				<option value="DEPOSIT"
					<%="DEPOSIT".equals(request.getAttribute("type")) ? "selected" : ""%>>
					Deposit</option>

				<option value="WITHDRAW"
					<%="WITHDRAW".equals(request.getAttribute("type")) ? "selected" : ""%>>
					Withdraw</option>

				<option value="TRANSFER"
					<%="TRANSFER".equals(request.getAttribute("type")) ? "selected" : ""%>>
					Transfer</option>
			</select> <label>Amount</label> <select name="amountSort">

				<option value="DEFAULT"
					<%="DEFAULT".equals(request.getAttribute("amountSort")) ? "selected" : ""%>>
					Default</option>

				<option value="ASC"
					<%="ASC".equals(request.getAttribute("amountSort")) ? "selected" : ""%>>
					Low to High</option>

				<option value="DESC"
					<%="DESC".equals(request.getAttribute("amountSort")) ? "selected" : ""%>>
					High to Low</option>

			</select> <label>Date</label> <select name="dateSort">

				<option value="DESC"
					<%="DESC".equals(request.getAttribute("dateSort")) ? "selected" : ""%>>
					Newest First</option>

				<option value="ASC"
					<%="ASC".equals(request.getAttribute("dateSort")) ? "selected" : ""%>>
					Oldest First</option>

			</select>

			<button type="submit">Apply Filter</button>

		</form>

		<table>

			<tr>

				<th>ID</th>
				<th>Type</th>
				<th>Amount</th>
				<th>Balance</th>
				<th>Receiver</th>
				<th>Description</th>
				<th>Status</th>
				<th>Date</th>

			</tr>

			<%
			for (TransactionDTO t : transactions) {
			%>

			<tr>

				<td><%=t.getTransactionId()%></td>

				<td><%=t.getTransactionType()%></td>

				<td>₹ <%=t.getAmount()%></td>

				<td>₹ <%=t.getBalanceAfterTransaction()%></td>

				<td><%=t.getReceiverAccountNumber() == null ? "-" : t.getReceiverAccountNumber()%></td>

				<td><%=t.getDescription()%></td>

				<td><%=t.getStatus()%></td>

				<td><%=t.getTransactionDate()%></td>

			</tr>

			<%
			}
			%>

		</table>

		<a href="${pageContext.request.contextPath}/dashboard" class="back">

			Back To Dashboard </a>

	</div>

</body>
</html>