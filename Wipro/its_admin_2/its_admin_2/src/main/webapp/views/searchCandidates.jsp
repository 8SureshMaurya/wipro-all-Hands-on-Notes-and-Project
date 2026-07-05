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

                    <h3 class="text-center">Search Candidates Profiles</h3>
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
                                        <label>Candidate Experience </label>
                                        <input type="number" class="form-control" min="1" name="experience" required>
                                    </div>
                                    <div class="col-12 mb-3">
                                        <label>Candidate Skill</label>
                                        <input type="text" class="form-control" pattern="^[^\s].*" minlength="3" maxlength="200"
                                            name="skills" required>
                                    </div>
                                    <div class="col-12 mb-3">
                                        <label>Candidate Qualification</label>
                                        <input type="text" class="form-control" pattern="^[^\s].*" minlength="3" maxlength="200"
                                            name="qualification" required>
                                    </div>

                                    <div class="col-12 ">
                                        <button class="btn btn-dark">Search Candidates</button>
                                    </div>
                                </div>
                            </form>
                        </div>

                        <div class="col-md-12 p-2">
                            <table class="table table-bordered">
                                <thead>
                                    <th>Candidate Name</th>
                                    <th>Candidate Email</th>
                                    <th>Skills</th>
                                    <th>Qualification</th>
                                    <th>Experience</th>
                                    <th>Rating</th>
                                    <th>Share Status</th>
                                    <th>Share</th>
                                </thead>
                                <c:forEach items="${showSearchResult? candidates : allCandidates}" var="candidate">
                                    <tr>
                                        <td>${candidate.name}</td>
                                        <td>${candidate.email}</td>
                                        <td>${candidate.skills}</td>
                                        <td>${candidate.qualification}</td>
                                        <td>${candidate.experience}</td>
                                        <td>${candidate.rating}</td>
                                        <td>${candidate.published ? "Shared With HR" : "Not Shared Yet"}</td>
                                        <td>
                                            <a href="/admin/share/${candidate.id}" class="btn btn-primary">Share To HR</a>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </table>

                        </div>

                    </div>

                </div>

        </body>

        </html>