<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>

<head>

<title>Patient Login</title>

<link rel="stylesheet" href="login.css">

</head>

<body>

	<div class="login-container">

		<h2>Patient Login</h2>

		<form action="verify-login" method="post">

			<label>Username</label> <br> <input type="text" name="username"
				placeholder="Enter Patient's Name" required> <br>
			<br> <label>Password</label> <br> <input type="password"
				name="password" placeholder="Enter Password" required> <br>
			<br>

			<button type="submit">Login</button>

		</form>

		<br>

		<h3 style="color: red;">${msg}</h3>

		<a href="register-page" class="register-link"> New Patient? Register
			Here </a>

	</div>

</body>

</html>