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

                    <h3 class="text-center">SCHEDULED INTERVIEW LIST</h3>
                    <div class="row">
                        <div class="col-md-12 p-3">
                        <c:if test="${error}">
                                                                <div class=" mt-2">
                                                                    <div class="alert alert-warning" role="alert">
                                                                        <div>${message}</div>
                                                                    </div>
                                                                </div>
                                                            </c:if>
                            <table class="table table-bordered">
                                <tr>

                                    <th>Published</th>
                                    <th>Date</th>
                                    <th>Time</th>
                                    <th>Pane</th>
                                    <th>Panel Name</th>
                                    <th>Applicant Name</th>
                                    <th>Applicant Email</th>
                                    <th>Result</th>
                                    <th>Rating</th>
                                    <th>Remark By Panel</th>
                                    <th>Action</th>
                                </tr>
                                <c:forEach items="${interviews}" var="interview">
                                    <tr>
                                        <td>${interview.published ? "PUBLISHED" : "NOT PUBLISHED"}</td>
                                        <td>${interview.date}</td>
                                        <td>${interview.time}</td>
                                        <td>${interview.panelType}</td>
                                        <td>${interview.panel.name}</td>
                                        <td>${interview.candidate.name}</td>
                                        <td>${interview.candidate.email}</td>
                                        <td>${interview.result}</td>
                                        <td>${interview.rating}</td>
                                        <td>${interview.remark}</td>

                                        <td>
                                        <a href="/admin/interview-publish/${interview.id}" class="btn btn-primary">Final decision</a>
                                        <a href="/admin/interview-result-publish/${interview.id}" class="btn btn-warning">Publish</a>
                                        </td>
                                    </tr>
                                </c:forEach>
                            </table>

                        </div>
                    </div>

                </div>

        </body>

        </html>