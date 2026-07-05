<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>

</head>
<body style="background-image:url('https://static.vecteezy.com/system/resources/previews/006/549/377/original/modern-color-travel-agency-logo-and-suitcase-and-plane-design-concept-free-vector.jpg');">
<a href="back1"><button type="submit">Back</button></a>
<a href="/logout"><button>Logout</button> </a>
<center>
<h2>Edit details of traveler</h2>
<form action="/addvehicle" method="post">

<label for="vId">vid</label>
<input type="text" name="vId"  value="${uv.vId }" required><br><br>

<label for="Name">Name</label>
<input type="text" name="Name" value="${uv.Name }" required><br><br>

<label for="Types">Types</label>
<input type="text" name="Types" value="${uv.Types }" required><br><br>

<label for="AC">AC</label>
<input type="text" name="AC" value="${uv.AC }" required><br><br>

<label for="RegisterNo">RegisterNo</label>
<input type="text" name="RegisterNo" value="${uv.RegisterNo }" required><br><br>

<label for="Seating">Seating</label>
<input type="number" name="Seating" min="1" value="${uv.Seating }" required><br><br>

<label for="Kmprice">Kmprice</label>
<input type="number" name="Kmprice" min="1" value="${uv.Kmprice }" required><br><br>

<input type="submit" value="submit">
</form>
</center>
</body>
</html>