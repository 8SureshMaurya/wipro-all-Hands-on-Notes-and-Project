<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %> 
    
<!DOCTYPE html>
<html>
<head>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %> 
<meta charset="UTF-8">

<title>Insert title here</title>

<style>
  table {
    border-collapse: collapse;
    width: 100%;
  }

  th, td {
    padding: 8px;
    text-align: left;
    border-bottom: 1px solid #ddd;
  }

  th {
    background-color: #f2f2f2;
    font-weight: bold;
  }

  tr:hover {
    background-color: #f5f5f5;
  }
</style>

</head>
<body>
<a href="back1"><button type="submit">Back</button></a>
<a href="/logout"><button>Logout</button> </a>

<table border="1">
<tr>
<th>reservationID</th>
<th>customerDetails</th>

<th>bookingDate</th>

<th>journeyDate</th>
<th>vehicleDetails</th>

<th>driverDetails</th>
<th>bookingStatus</th>

<th>totalFare</th>
<th>boardingPoint</th>
<th>dropPoint</th>





</tr>

<c:forEach items="${w }" var="v">
<tr>

<th>${v.reservationID}</th>
<th>${v.customerDetails}</th>
<th>${v.bookingDate}</th>

<th>${v.journeyDate}</th>
<th>${v.vehicleDetails}</th>

<th>${v.driverDetails}</th>
<th>${v.bookingStatus }</th>

<th>${v.totalFare}</th>
<th>${v.boardingPoint }</th>
<th>${v.dropPoint}</th>



</tr>


</c:forEach>


</table>

</body>
</html>