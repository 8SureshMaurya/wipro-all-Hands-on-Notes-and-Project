<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>

<head>
<meta charset="ISO-8859-1">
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
                <li><a href="./">View Resource</a></li>
                <li><a href="insert">Add Resource</a></li>
                <li><a href="reservation">View Reservation</a></li>
                <li><a href="../logout">Logout</a></li>
            </ul>
        </div>

	<div class="container mt-3">

		<h1 style="color:white" >Reservation Table </h1><br>
		<div class="row">

			<table border="1" class="table table-hover">
				<thead class="table-dark">
					<tr>
						<th scope="col">Res_id</th>
						<th scope="col">User_id</th>
						<th scope="col">R_id</th>
						<th scope="col">Start date</th>
						<th scope="col">Duration</th>
						<th scope="col">Status</th>
						<th scope="col">Approval</th>
						<th scope="col">Rejection</th>
					</tr>					
				</thead>
				<tbody>
 				<c:forEach var="re" items="${reservationlist}">
  						<tr>
							<td style="color:white" class="table-plus">${re.resid}</td>
							<td style="color:white" >${re.user.uid}</td>
							<td style="color:white" >${re.res.rid}</td>
							<td style="color:white" >${re.startdate}</td>
							<td style="color:white" >${re.duration}</td>
							<td style="color:white" >${re.status}</td>
							<td><a href="approve?resid=${re.resid}" class="btn btn-success">
									Approve </a></td>
							<td><a href="reject?resid=${re.resid}"
								class="btn btn-danger"> Reject</a></td>
						</tr>
					</c:forEach>
  				</tbody>
			</table>
		</div>
	</div>

</body>
 
</html>