<!DOCTYPE html>
<html>

<head>

<title>Register patient</title>

<link rel="stylesheet" href="register.css">

</head>

<body>

	<div class="register-container">

		<h2>patient Registration</h2>

		<form action="add-patient" method="post">

			<label>Name</label> <input type="text" name="name"
				placeholder="Enter Staff Name" required> 
				<label>Age</label>

			<input type="number" name="age" placeholder="Enter Age" required>

			<label>Email</label> <input type="email" name="email"
				placeholder="Enter Email" required> 
				
				
			<label>Disease</label> <input type="text" name="disease"
				placeholder="Enter disease" required> 



				
				<label>Department</label>
				<input type="text"
				name="department" placeholder="department" required> <label>Mobile</label>

			<input type="text" name="mobile" placeholder="Enter Mobile Number"
				required> <label>User-name</label> <input type="text"
				name="username" placeholder="Create Username" required> <label>Password</label>

			<input type="password" name="password" placeholder="Create Password"
				required>

			<button type="submit" class="register-btn">Register patient</button>

		</form>

	</div>

</body>

</html>