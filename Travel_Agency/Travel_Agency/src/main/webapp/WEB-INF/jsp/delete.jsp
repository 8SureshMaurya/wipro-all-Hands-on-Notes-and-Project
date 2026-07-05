<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<script type="text/javascript">
    var elems = document.getElementsByClassName('confirmation');
    var confirmIt = function (e) {
        if (!confirm('Are you sure?')) e.preventDefault();
    };
    for (var i = 0, l = elems.length; i < l; i++) {
        elems[i].addEventListener('click', confirmIt, false);
    }
</script>
</head >
<body align="center" style="background-image:url('https://static.vecteezy.com/system/resources/previews/006/549/377/original/modern-color-travel-agency-logo-and-suitcase-and-plane-design-concept-free-vector.jpg');">
<a href="back1"><button type="submit">Back</button></a>
<a href="/logout"><button>Logout</button> </a>
<br><br><br>
<form action="/deletesend" method="post">
<small style="color: red"><b>${err}<b/></small><br>
<label for="id">id</label>
<input type="text"  name="id">

<input type="submit" value="submit" id="delete" class="confirmation" onclick="return confirm('Are you sure?')">
</form>

</body>
</html>