<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
    <%@include file="./base.jsp"%>
 <link rel="stylesheet" href="css/login1.css">
<style type="text/css">
.box{
	padding: 12px;
	width: 25%;
	margin: 15px;
	border: 2px solid black;
	outline: none;
	border-radius: 25px;
	}
	.submit{
	padding: 15px 30px;
	width: 30%;
	margin-top: 20px;
	background-color: blue;
	color: white;
	font-weight: bold;
	border: none;
	outline: none;
	border-radius: 20px;
}
	
</style>
<style type="text/css">

*{
    margin: 0;
    padding: 0;
    font-family: sans-serif;
}
.banner{
    width: 100%;
    height: 100vh;
    
    background-size: cover;
    background-position: center;
}
.navbar{
    width: 85%;
    margin: auto;
    padding: 35px 0;
    display: flex;
    align-items: center;
    justify-content: space-between;
    
}

.navbar ul li{
    list-style: none;
    display: inline-block;
    margin: 0 20px;
    position: relative;
    margin-top:25px;
}
.navbar ul li a{
    text-decoration: none;
    color: #fff;
    text-transform: uppercase;
}
.navbar ul li ::after{
    content: '';
    width: 0;
    height: 3px;
    background: #009688;
    position: absolute;
    left: 0;
    bottom: -10px;
    transition: 0.5s;
}
.navbar ul li:hover ::after{
    width: 100%;

}
.content{
    width: 100%;
    position: absolute;
    top: 50%;
    transition: translateY(-50%);
    text-align: center;
    color: #fff;
}

 </style>'/
 ;
<title>RESOURCE BLOCKER</title>
<link rel="stylesheet" href="css/login1.css">
</head>
<body class="text-center" style="background-image:url('https://img.freepik.com/free-vector/geometric-science-education-background-vector-gradient-blue-digital-remix_53876-125993.jpg?w=740&t=st=1686075553~exp=1686076153~hmac=e2e5cdcfb2b0601e41948c9dd358078db1edc13ebd4748abbe7bc277037a9e32');background-size:100%;">
<div class ="banner">
        <div class="navbar">
            <h1 Style="color:white">RESOURCE BLOCKER</h1>
            <ul>
                <li><a href="./">View Resource</a></li>
                <li><a href="insert">Add Resource</a></li>
                <li><a href="reservation">View Reservation</a></li>
                <li><a href="../logout">Logout</a></li>
            </ul>
        </div>
	<br><br>
	<header>
	<h1 style="color:white">Add Resources</h1>
	</header><br>
	 <div class="container mt-8">
		<form action="addresource" method="post" >
        <input type="hidden" name="rid" value="${r.rid} ">
       
        <label style="color:white; font-size:20px;">Resource type      &nbsp &nbsp &nbsp </label><input type="text" name="rtype"  class="box" value="${r.rtype}  " required="required"><br>
        <label style="color:white; font-size:20px;">Resource name       &nbsp &nbsp  </label><input type="text" name="rname" class="box" value="${r.rname}" required="required"><br>
        <label style="color:white; font-size:20px;">Resource location    </label>:<input type="text" name="location" class="box"  value="${r.location}" required="required"><br>
        <label style="color:white; font-size:20px;">Resource capacity    </label><input type="number" name="capacity" class="box" value="${r.capacity}" required="required"><br>
		<input class="submit"type="submit" id="submit">
</form>
		
	</div>
</body>
</html>


