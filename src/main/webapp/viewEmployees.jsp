<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="com.ems.model.Employee" %>
<!DOCTYPE html>
<html>
<head>
	<title>All Employees</title>
	<link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <h2>Employee List</h2>
    <table border="1" cellpadding="8">
        <tr>
            <th>ID</th><th>Name</th><th>Email</th><th>Department</th>
            <th>Salary</th><th>Join Date</th><th>Actions</th>
        </tr>
        <%
            List<Employee> employees = (List<Employee>) request.getAttribute("employees");
            for (Employee emp : employees) {
        %>
        <tr>
            <td><%= emp.getEmpId() %></td>
            <td><%= emp.getEmpName() %></td>
            <td><%= emp.getEmpEmail() %></td>
            <td><%= emp.getEmpDepartment() %></td>
            <td><%= emp.getEmpSalary() %></td>
            <td><%= emp.getEmpJoinDate() %></td>
            <td>
       <a href="editEmployee?empId=<%= emp.getEmpId() %>">Edit</a>
       <a href="deleteEmployee?empId=<%= emp.getEmpId() %>">Delete</a>
   </td>
        </tr>
        <% } %>
    </table>
    <br/>
    <a href="index.jsp" class="back-link">Add Another Employee</a>
</body>
</html>