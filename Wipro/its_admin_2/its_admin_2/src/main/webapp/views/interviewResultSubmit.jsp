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

                    <h3 class="text-center">INTERVIEW FINAL DECISION</h3>
                    <div class="row">
                        <div class="col-md-6">
                            <form action="#" method="post">
                                <div class="row">
                                    <c:if test="${error}">
                                        <div class=" mt-2">
                                            <div class="alert alert-warning" role="alert">
                                                <div>${message}</div>
                                            </div>
                                        </div>
                                    </c:if>
                                    <input type="hidden" name="id" value="${interviewId}">

                                    <div class="col-6 mb-3">
                                        <label>Final Decision</label>
                                        <select class="form-control" name="result" required>
                                            <option value="HIRED">HIRED</option>
                                            <option value="NOT HIRED">NOT HIRED</option>
                                        </select>
                                    </div>
                                    <div class="col-6 mb-3">
                                        <label>Remark</label>
                                        <input type="text" class="form-control" name="remark" required>
                                    </div>


                                    <div class="col-6 ">
                                        <button class="btn btn-danger">SUBMIT</button>
                                    </div>
                                </div>
                            </form>
                        </div>
                    </div>

                </div>

        </body>

        </html>