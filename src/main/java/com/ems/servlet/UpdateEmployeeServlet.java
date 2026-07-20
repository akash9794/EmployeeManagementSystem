package com.ems.servlet;

import java.io.IOException;
import java.sql.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ems.dao.EmployeeDAO;
import com.ems.dao.EmployeeDAOImpl;
import com.ems.model.Employee;

@WebServlet("/updateEmployee")
public class UpdateEmployeeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private EmployeeDAO dao = new EmployeeDAOImpl();

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int id = Integer.parseInt(req.getParameter("empId"));
        String name = req.getParameter("empName");
        String email = req.getParameter("empEmail");
        String dept = req.getParameter("empDepartment");
        double salary = Double.parseDouble(req.getParameter("empSalary"));
        Date joinDate = Date.valueOf(req.getParameter("empJoinDate"));

        dao.updateEmployee(new Employee(id, name, email, dept, salary, joinDate));
        resp.sendRedirect("viewEmployees");
    }
}