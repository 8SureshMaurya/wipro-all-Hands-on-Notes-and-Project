<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
    <%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
        <!doctype html>
        <html lang="en">

        <head>
                    <meta charset="utf-8">
                    <meta ̦name="viewport" content="width=device-width, initial-scale=1">
                    <link
                      href="https://cdnjs.cloudflare.com/ajax/libs/mdb-ui-kit/6.4.0/mdb.min.css"
                      rel="stylesheet"
                    />
                    <title>Interview APP</title>
                </head>

        <body>



            <div class="container mt-4">

                <h3 class="text-center">Reset Password</h3>
                <div class="row">
                    <div class="col-md-4 offset-md-4">
                        <form action="#" method="post">
                            <div class="row">
                            <c:if test="${error}">
                                                        <div class=" mt-2">
                                                            <div class="alert alert-warning" role="alert">
                                                                <div>${message}</div>
                                                            </div>
                                                        </div>
                                                    </c:if>
                                <div class="col-12 mb-3">
                                    <label>Username</label>
                                    <input type="text" class="form-control" name="username" required>
                                </div>
                                <div class="col-6 mb-3">
                                    <label>Old Password</label>
                                    <input type="password" class="form-control" name="name" required>
                                </div>
                                <div class="col-6 mb-3">
                                    <label>New Password</label>
                                    <input type="password" class="form-control"
                                        pattern="^(?=.*[A-Za-z])(?=.*\d)(?=.*[@$!%*#?&])[A-Za-z\d@$!%*#?&]{8,}$"
                                        minlength="8" maxlength="255" name="password" required>
                                </div>
                                <div class="col-6 ">
                                    <button class="btn btn-dark" type="submit">Reset Password</button>
                                </div>
                                <div class="col-6 ">
                                    <a href="/login" >Login</a>
                                </div>
                            </div>
                        </form>
                    </div>
                </div>

            </div>

        </body>

        </html>