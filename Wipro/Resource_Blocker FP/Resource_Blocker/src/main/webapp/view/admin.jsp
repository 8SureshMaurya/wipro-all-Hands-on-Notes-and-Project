<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>

<head>
<meta charset="ISO-8859-1">
   <meta name="viewport" content="width=device-width, initial-scale=1.0">`
<%@include file="./base.jsp"%>  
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
    padding: 80px 40;
    display: flex;
    align-items: center;
    justify-content: space-between;
}

.navbar ul li{
    list-style: none;
    display: inline-block;
    margin: 0 20px;
    position: relative;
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
 
 </style>
</head >
<body class="text-center" style="background-color:#2c3e50 ; background-size:100%;">
<div class ="banner">

        <div class="navbar">
            <h1 Style="color:white">RESOURCE BLOCKER</h1>
            <ul>
            <br>
            <br>
                <li><a href="./">View Resource</a></li>
                <li><a href="insert">Add Resource</a></li>
                <li><a href="reservation">View Reservation</a></li>
                <li><a href="/forgotpassword">Update Password</a></li>
                <li style="margin-left:250px;"><a href="../logout">Logout</a></li>
            </ul>
        </div>
	<div class="container mt-3">
		<h1 style="color:white"> Resource Available </h1><br>
				<h2 align="center" style="color:blue">${msg}</h2> 
 	
		<div class="row">
			<table border="1" class="table table-hover">
				<thead class="table-dark">
					<tr>
						<th scope="col">Rid</th>
						<th scope="col">Rtype</th>
						<th scope="col">Rname</th>
						<th scope="col">Location</th>
						<th scope="col">Capacity</th>
						<th scope="col">Edit</th>
						<th scope="col">Delete</th>
					</tr>					
				</thead>
				<tbody>
 				<c:forEach var="res" items="${resource}">
  						<tr>
							<td style="color:white" class="table-plus">${res.rid}</td>
							<td style="color:white">${res.rtype}</td>
							<td style="color:white">${res.rname}</td>
							<td style="color:white">${res.location}</td>
							<td style="color:white">${res.capacity}</td>
							<td ><a href="editResource?rid=${res.rid}" class="btn btn-info">
									Update </a></td>
							<td><a href="deleteResource?rid=${res.rid}"
								class="btn btn-primary"> Delete </a></td>
						</tr>
					</c:forEach>
  				</tbody>
			</table>
		</div>
	</div>

</body>

</html>