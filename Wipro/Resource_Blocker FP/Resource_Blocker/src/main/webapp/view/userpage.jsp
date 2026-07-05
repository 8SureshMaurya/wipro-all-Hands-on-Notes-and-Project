<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>UserPage</title>
<%@include file="./base.jsp"%>  

</head>
<body class="text-center" style="background-color:#2c3e50 ; background-size:100%;">
<div class="container">

   <p style="  color:white; font-size:40px;   font-family: Papyrus,  Fantasy; text-align:center" class="container mt-3" >Welcome To User Page </p>  

  <div class="col-2 mx-auto">
  </div>
  </div>
<div class="container mt-3">

		<h1 style="color:white" >Resource Available to reserve </h1><br>
		<div class="row">

			<table border="1" class="table table-hover">
				<thead class="table-dark">
					<tr>
						<th scope="col">resid</th>
						<th scope="col">Resource Type</th>
						<th scope="col">Resource Name</th>
						<th scope="col">Available From</th>
						<th scope="col">duration</th>
						<th scope="col">Capacity</th>
						<th scope="col">status</th>
						<th scope="col">Reserve</th>
					</tr>					
				</thead>
				<tbody>
  						<tr>
							<td style="color:white" class="table-plus">4</td>
							<td style="color:white" >Assets</td>
							<td style="color:white" >Lap</td>
							<td style="color:white" >2023-05-10</td>
							<td style="color:white" >10 Days</td>
							<td style="color:white" >100</td>
							<td style="color:white" >pending</td>
							<td><a href="#" class="btn btn-info">
									Reserve</a></td>
						</tr>
  				</tbody>
  				
  				<tbody>
  						<tr>
							<td style="color:white" class="table-plus">2</td>
							<td style="color:white" >Meeting</td>
							<td style="color:white" >Conference Room</td>
							<td style="color:white" >2022-04-04</td>
							<td style="color:white" >3 Days </td>
							<td style="color:white" >1</td>
							<td style="color:white" >pending</td>
							<td><a href="#" class="btn btn-info">
									Reserve</a></td>
						</tr>
  				</tbody>
			</table>
		</div>
	</div>
</body>
</html>