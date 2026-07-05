<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
    <%@include file="./base.jsp"%>
 <link rel="stylesheet" href="css/login1.css">
<style type="text/css">
body {
	background-color: antiquewhite;
}
</style>
<title>User Registration Page</title>
</head>
<body class="text-center" style="background-color:#2c3e50 ; background-size:100%;">
	<h1 align="center"style="background-color:lightgrey">Registration Page for user</h1>
	</header>  
	  <div class="container mt-8">
		<form action="register"  method="POST">
		<h2 align="center">SIGNUP</h2>
		<h2 align="center" style="color:red">${msg}</h2>
		<label style="font-size:2vw">User Name :</label><input type="text" name="Username" class="box" placeholder="Enter UserName" required><br>
		<label style="font-size:2vw">Password :</label><input type="password" name="Password" class="box" placeholder="Enter Password" required><br>
		<label style="font-size:2vw">Designation :</label><input type="text" name="designation" class="box" placeholder="Enter  Designation" required><br>
		<label style="font-size:2vw">Location :</label><input type="text" name="location" class="box" placeholder="Enter Location" required>
		<input class="text-center"type="submit" id="submit"> <br><br><br>
		</form>
	</div>

</body>
</html>
