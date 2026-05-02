<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Update Employee</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <style>
        body { background-color: #f8f9fa; }
        .container { margin-top: 50px; background: white; padding: 30px; border-radius: 8px; box-shadow: 0 0 10px rgba(0,0,0,0.1); max-width: 600px; }
        .error-msg { color: #dc3545; margin-bottom: 15px; }
    </style>
</head>
<body>

<div class="container">
    <h2>Update Employee</h2>

    <c:if test="${not empty error}">
        <div class="alert alert-danger">${error}</div>
    </c:if>

    <form:form action="/updateEmployee" modelAttribute="employee" method="POST">
        <!-- Hidden field for ID so it gets updated instead of created -->
        <form:hidden path="id" />

        <div class="mb-3">
            <label class="form-label">First Name</label>
            <form:input path="firstName" cssClass="form-control" required="required" />
        </div>
        
        <div class="mb-3">
            <label class="form-label">Last Name</label>
            <form:input path="lastName" cssClass="form-control" required="required" />
        </div>
        
        <div class="mb-3">
            <label class="form-label">Email</label>
            <form:input path="email" type="email" cssClass="form-control" required="required" />
        </div>

        <div class="mb-3">
            <label class="form-label">Department</label>
            <form:select path="department.id" cssClass="form-select">
                <c:forEach var="dept" items="${departments}">
                    <form:option value="${dept.id}" selected="${dept.id == employee.department.id ? 'selected' : ''}">${dept.name}</form:option>
                </c:forEach>
            </form:select>
        </div>

        <button type="submit" class="btn btn-primary w-100">Update Employee</button>
        <a href="/" class="btn btn-secondary w-100 mt-2">Back to List</a>
    </form:form>
</div>

</body>
</html>
