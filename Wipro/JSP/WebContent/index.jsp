<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<%="Welcome to JSP" %>
<p>4+5</p>
<%=4+5 %>
<body bgcolor="white">
<%java.util.Date d=new java.util.Date(); %>
<%=d%>
<%if(d.getHours()<12){%>Good Morning
<%}else if(d.getHours()>12){%>Good Afternoon
<%}else {%>Good Evening<%}%>

</body>
</html>