<%@ page import="java.util.List"%>
<%@ page import="com.springJsp.Hospital.Management.System.Patient"%>

<!DOCTYPE html>
<html>

<head>
<title>All Patient</title>
<link rel="stylesheet" href="allpatient.css">
</head>

<body>

	<h2>All Patient Records</h2>

	<table border="1">


		<tr>
			<th>ID</th>
			<th>Name</th>
			<th>Age</th>
			<th>Email</th>
			<th>Department</th>
			<th>disease</th>
			<th>Mobile</th>
		</tr>

		<%
		List<Patient> patientList = (List<Patient>) request.getAttribute("patientList");

		for (Patient p : patientList) {
		%>

		<tr>

			<td><%=p.getPatientId()%></td>
			<td><%=p.getName()%></td>
			<td><%=p.getAge()%></td>
			<td><%=p.getEmail()%></td>
			<td><%=p.getDepartment()%></td>
			<td><%=p.getDisease()%></td>
			<td><%=p.getMobile()%></td>

		</tr>

		<%
		}
		%>

	</table>

	<br>
	<br>

	<a href="/dashboard" class="back-btn">
    Back To Dashboard
</a>
</body>

</html>