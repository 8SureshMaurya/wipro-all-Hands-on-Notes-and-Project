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

                    <h3 class="text-center">Sign In</h3>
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
                                    <div class="col-6 mb-3">
                                        <label>Username</label>
                                        <input type="text" class="form-control" name="username" required>
                                    </div>
                                    <div class="col-6 mb-3">
                                        <label>Password</label>
                                        <input type="password" class="form-control" name="password" required>
                                    </div>
                                    <div class="col-6 ">
                                        <button class="btn btn-dark">Sign In</button>
                                    </div>
                                    <div class="col-6 ">
                                        <a href="/change-password">Change Password</a>
                                    </div>
                                </div>
                            </form>
                        </div>
                    </div>

                </div>

        </body>

        </html>