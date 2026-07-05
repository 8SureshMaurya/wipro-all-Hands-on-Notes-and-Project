
<body class="text-center" style="background-image:url('')">
<section class="vh-100 " class="bg-image bgimage" >
  <div class="container py-5 h-100">
    <div class="row d-flex align-items-center justify-content-center h-100">
      <div class="col-12 col-lg-9 col-xl-7">
        <!--  <img src="https://mdbcdn.b-cdn.net/img/Photos/new-templates/bootstrap-login-form/draw2.svg"
          class="img-fluid" alt="Phone image"> -->
      </div>
      
     <div class="col-md-12 col-lg-9 col-xl-7 offset-xl-1">
      <h3 class="mb-4 pb-2 pb-md-0 mb-md-5">LOGIN FORM</h3>
      <%@include file="businessMessage.jsp" %>
        <form method="post" action="${pageContext.request.contextPath}/auth" modelAttribute="form">
          <!-- Email input -->
          <div class="form-outline mb-4">
          <label class="form-label" for="form1Example13">Email address</label>
          <input type="email" id="form1Example13" class="form-control form-control-lg" name="email" />
          </div>

          <!-- Password input -->
          <div class="form-outline mb-4">
            <label class="form-label" for="form1Example23">Password</label>
            <input type="password" id="form1Example23" class="form-control form-control-lg" name="password" />
            </div>
          
          <div class="d-flex justify-content-around align-items-center mb-4">
          <!-- Submit button -->
          <button type="submit" class="btn btn-primary btn-lg btn-block">Sign in</button>

        </form>
      </div>
    </div>
  </div>
</section>
</body>