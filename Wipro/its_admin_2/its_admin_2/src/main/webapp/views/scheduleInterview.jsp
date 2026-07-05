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

                    <h3 class="text-center">Schedule new interview</h3>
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
                                                                            <label>Interview Date</label>
                                                                            <input type="date" class="form-control" name="date" required>
                                                                        </div>
                                                                        <div class="col-4 mb-3">
                                                                            <label>Interview Time</label>
                                                                            <input type="time" class="form-control" name="time" required>
                                                                        </div>

                                    <div class="col-4 mb-3">
                                        <label>Select Interview Panel</label>
                                        <select class="form-control" name="panel.id" required>
                                            <c:forEach items="${panels}" var="panel">
                                                <option value="${panel.id}">${panel.name} | Peoples ${panel.noOfPeople}
                                                </option>
                                            </c:forEach>
                                        </select>
                                    </div>
                                    <div class="col-4 mb-3">
                                                                            <label>Interview Round Type</label>
                                                                            <select class="form-control" name="panelType" required>
                                                                                <option value="TECH">Technical Interview</option>
                                                                                <option value="HR">HR Interview</option>
                                                                            </select>
                                                                        </div>

                                    <div class="col-8 mb-3">
                                        <label>Select Candidate</label>
                                        <select class="form-control" name="candidate.id" required>
                                            <c:forEach items="${candidates}" var="candidate">
                                                <option value="${candidate.id}">${candidate.name} | ${candidate.email} | ${candidate.qualification}
                                                </option>
                                            </c:forEach>
                                        </select>
                                    </div>

                                    <div class="col-6 ">
                                        <button class="btn btn-dark">Create Schedule</button>
                                    </div>
                                </div>
                            </form>
                        </div>
                    </div>

                </div>

        </body>

        </html>