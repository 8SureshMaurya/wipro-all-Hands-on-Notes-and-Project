<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<nav class="navbar navbar-expand-lg navbar-light bg-light">
        <div class="container-fluid">
            <a class="navbar-brand" href="#">ITS</a>
            <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNavAltMarkup"
                aria-controls="navbarNavAltMarkup" aria-expanded="false" aria-label="Toggle navigation">
                <span class="navbar-toggler-icon"></span>
            </button>
            <div class="collapse navbar-collapse" id="navbarNavAltMarkup">
                <div class="navbar-nav">

                    <c:if test="${loggedIn}">
                        <a class="nav-link active" href="/admin">Home</a>
                        <a class="nav-link active" href="/admin/add-candidate">Add Candidate</a>
                        <a class="nav-link active" href="/admin/schedule-interview">Schedule Interview</a>
                        <a class="nav-link active" href="/admin/all-interviews">Interviews</a>
                        <a class="nav-link active" href="/admin/search-candidates">Search Candidates</a>
                        <a class="nav-link active" href="/logout">Logout</a>
                    </c:if>
                </div>
            </div>
        </div>
</nav>