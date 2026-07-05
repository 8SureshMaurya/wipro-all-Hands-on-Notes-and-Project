 <%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
 
<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title >Signup Page</title>
     <link rel="stylesheet" href="css/login1.css">
    
    <%@include file="./base.jsp"%> 
 </head>

<body class="text-center" style="background-image:url('https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRDCIQhBFvy39pOxgX4jG7BgFisglGbFlr6Hw&usqp=CAU');background-size:100%;">

<header>
	<h1 align="center"style="background-color:#c4e0e5">RESOURCE BLOCKER</h1>
	</header>   
      <div class="container mt-8">
       
		<form action="login1"  method="post">
		<h2 align="center"><b>ADMIN</b></h2>
		<h2 align="center" style="color:red">${msg}</h2> 
		<label style="font-size:2vw">User Name:</label><input type="text" name="Username" class="box" placeholder="Enter UserName" required><br>
		<label style="font-size:2vw">Password:&nbsp &nbsp</label><input type="password" name="Password" class="box" placeholder="Enter Password" required>
       <input type="submit" id="submit" value="Login" >
   
		</form>
	</div>

</body>

</html> 


























