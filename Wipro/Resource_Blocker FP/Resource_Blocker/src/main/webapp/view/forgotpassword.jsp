<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>RESOURCE BLOCKER</title>
<style type="text/css">
body{
padding:40px;}
</style>
</head>
<body class="text-center" style="background-image:url('https://sso.toponseek.com/static/images/background-page.png');background-size:100%;">
<form action="forgotpassword" method="post" >
<center> <h2 style="color:white; font-size:50px;">Update Password</h2></center>
<center><div style="color:red">${error }</div><br>
<center>  <label style="color:white; font-size:20px;">User Name :  &nbsp &nbsp  &nbsp</label><input type="text" name="username"   ></center><br><br>
<center><label style="color:white; font-size:20px;">Current Password : </label><input type="password" name="password"   ></center><br><br>
<center><label style="color:white; font-size:20px;">New Password : </label> <input type="password" name="confirmpassword"   ></center><br><br>
<center><input style="font-size:30px;" type="submit" value"update"></center><br>
<!-- <center><input href="home" >Back</input></center> -->
</form>

</body>
</html>	