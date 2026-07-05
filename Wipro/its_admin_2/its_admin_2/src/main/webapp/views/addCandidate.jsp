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

            <%@ include file="navbar.jsp" %>

                    <div class="container mt-4">

                        <h3 class="text-center">Create new candidate</h3>
                        <div class="row">
                            <div class="col-md-12">
                                <form action="#" method="post">
                                    <div class="row">
                                        <c:if test="${error}">
                                            <div class=" mt-2">
                                                <div class="alert alert-warning" role="alert">
                                                    <div>${message}</div>
                                                </div>
                                            </div>
                                        </c:if>
                                        <div class="col-4 mb-3">
                                            <label>Candidate Full Name</label>
                                            <input type="text" class="form-control" pattern="^[^\s].*" minlength="3" maxlength="50"
                                                name="name" required>
                                        </div>
                                        <div class="col-4 mb-3">
                                            <label>Personal Email</label>
                                            <input type="email" class="form-control" name="email" required>
                                        </div>
                                        <div class="col-4 mb-3">
                                            <label>Work Experience</label>
                                            <input type="number" class="form-control" min="1" name="experience" required>
                                        </div>
                                         <div class="col-6 mb-3">
                                                                                    <label>Qualification</label>
                                                                                    <input type="text" class="form-control" pattern="^[^\s].*" minlength="3" maxlength="200"
                                                                                        name="qualification" required>
                                                                                </div>
                                        <div class="col-6 mb-3">
                                            <label>Skills (seperate with comma)</label>
                                            <input type="text" class="form-control" pattern="^[^\s].*" minlength="3" maxlength="200"
                                                name="skills" required>
                                        </div>


                                        <div class="col-6 ">
                                            <button class="btn btn-dark">Create Candidate</button>
                                        </div>
                                    </div>
                                </form>
                            </div>
                        </div>

                    </div>

        </body>

        </html>