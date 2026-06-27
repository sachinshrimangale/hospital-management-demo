<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>

<title>Dashboard</title>

<link rel="stylesheet" href="dashboard.css">

</head>

<body>

	<div class="dashboard-container">

		<h1>Patient Dashboard</h1>

		<hr>

		<h3>Get Patient By ID</h3>

		<form action="view-patient">

			<input type="number" name="patientId" placeholder="Enter Patient ID"
				required> <br>

			<button type="submit">Search Patient</button>

		</form>

		<p class="error-msg">${msg}</p>

		<br> <a href="view-all-patient">

			<button class="view-all">View All Patients</button>

		</a> <br>
		<br> <a href="/">

			<button class="logout">Logout</button>

		</a>

	</div>

</body>

</html>