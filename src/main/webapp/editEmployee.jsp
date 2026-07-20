<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="com.ems.model.Employee" %>
<!DOCTYPE html>
<html>
<head>
    <title>Edit Employee</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <h2>Edit Employee</h2>
    <%
        Employee emp = (Employee) request.getAttribute("employee");
    %>
    <form action="updateEmployee" method="post">
        <input type="hidden" name="empId" value="<%= emp.getEmpId() %>"/>

        <div>
            <label>Name</label>
            <input type="text" name="empName" value="<%= emp.getEmpName() %>" required/>
        </div>

        <div>
            <label>Email</label>
            <input type="email" name="empEmail" value="<%= emp.getEmpEmail() %>" required/>
        </div>

        <div>
            <label>Department</label>
            <input type="text" name="empDepartment" value="<%= emp.getEmpDepartment() %>"/>
        </div>

        <div>
            <label>Salary</label>
            <input type="number" step="0.01" name="empSalary" value="<%= emp.getEmpSalary() %>"/>
        </div>

        <div>
            <label>Join Date</label>
            <input type="date" name="empJoinDate" value="<%= emp.getEmpJoinDate() %>"/>
        </div>

        <input type="submit" value="Update Employee"/>
    </form>
    <a href="viewEmployees" class="back-link">Back to List</a>
</body>
</html>