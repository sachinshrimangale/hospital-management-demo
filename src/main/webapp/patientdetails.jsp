<%@ page contentType="text/html;charset=UTF-8"%>

<!DOCTYPE html>
<html>

<head>

<title>Hospital Details</title>

<link rel="stylesheet" href="patientdetails.css">

</head>

<body>

	<div class="staff-card">

		<h2>Hospital Details</h2>

		<hr>

		<div class="details">

			<h3>
				<span class="label">ID :</span> ${patient.patientId}
			</h3>

			<h3>
				<span class="label">Name :</span> ${patient.name}
			</h3>

			<h3>
				<span class="label">Age :</span> ${patient.age}
			</h3>
			
			<h3>
				<span class="label">Disease :</span> ${patient.disease}
			</h3>

			<h3>
				<span class="label">Email :</span> ${patient.email}
			</h3>

			<h3>
				<span class="label">Department :</span> ${patient.department}
			</h3>

			<h3>
				<span class="label">Mobile :</span> ${patient.mobile}
			</h3>

		</div>

		<a href="dashboard">

			<button class="back-btn">Back To Dashboard</button>

		</a>

	</div>

</body>

</html>