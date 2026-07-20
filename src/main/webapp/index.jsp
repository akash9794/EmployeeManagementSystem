<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
	<title>Employee Management System</title>
	<link rel="stylesheet" type="text/css" href="css/style.css">
</head>

<body>
    <h2>Add New Employee</h2>
<%
    String error = (String) request.getAttribute("error");
    if (error != null) {
%>
    <p style="color: red; text-align: center; font-weight: bold;"><%= error %></p>
<%
    }
%>
    <form action="addEmployee" method="post">
    <div class="form-row">
        <label>Name:</label>
        <input type="text" name="empName" required/>
    </div>
    <div class="form-row">
        <label>Email:</label>
        <input type="email" name="empEmail" required/>
    </div>
    <div class="form-row">
        <label>Department:</label>
        <input type="text" name="empDepartment"/>
    </div>
    <div class="form-row">
        <label>Salary:</label>
        <input type="number" step="0.01" name="empSalary"/>
    </div>
    <div class="form-row">
        <label>Join Date:</label>
        <input type="date" name="empJoinDate"/>
    </div>
    <input type="submit" value="Add Employee"/>
</form>
    <br/>
    <a href="viewEmployees" class="back-link">View All Employees</a>
</body>
</html>