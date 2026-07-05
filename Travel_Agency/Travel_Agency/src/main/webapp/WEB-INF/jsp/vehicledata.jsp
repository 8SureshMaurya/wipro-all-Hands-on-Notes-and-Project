<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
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

<script type="text/javascript">
    var elems = document.getElementsByClassName('confirmation');
    var confirmIt = function (e) {
        if (!confirm('Are you sure?')) e.preventDefault();
    };
    for (var i = 0, l = elems.length; i < l; i++) {
        elems[i].addEventListener('click', confirmIt, false);
    }
</script>

</head>
<body>
<h2>Details of traveler</h2>
<a href="back1"><button type="submit">Back</button></a>
<a href="/logout"><button>Logout</button> </a>
		<table border="1">
			<tr>
				<th>ID</th>
				<th>NAME</th>

				<th>TYPE</th>

				<th>REGISTRATION-NO</th>
				<th>-KM</th>

				<th>Seating</th>
				<th>Ac</th>
				
				<th>Update</th>
				<th>Delete</th>
			</tr>
			<c:forEach items="${w }" var="v">
				<tr>
					<th>${v.vId}</th>
					<th>${v.name}</th>
					<th>${v.types}</th>

					<th>${v.registerNo}</th>
					<th>${v.kmprice}</th>

					<th>${v.seating}</th>
					<th>${v.AC }</th>
					
					<th><a href="update?vid=${v.vId}" onclick="return confirm('Are you sure?')">Update</a></th>
					<th><a href="del?vid=${v.vId}" onclick="return confirm('Are you sure?')">Delete</a></th>
				</tr>
			</c:forEach>
		</table>
</body>
</html>