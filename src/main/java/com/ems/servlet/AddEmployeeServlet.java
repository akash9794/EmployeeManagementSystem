package com.ems.servlet;

import java.io.IOException;
import java.sql.Date;
import java.util.regex.Pattern;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ems.dao.EmployeeDAO;
import com.ems.dao.EmployeeDAOImpl;
import com.ems.model.Employee;

@WebServlet("/addEmployee")
public class AddEmployeeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private EmployeeDAO dao = new EmployeeDAOImpl();
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)*\\.[a-zA-Z]{2,}$");

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String name = req.getParameter("empName");
        String email = req.getParameter("empEmail");
        String dept = req.getParameter("empDepartment");
        String salaryStr = req.getParameter("empSalary");
        String joinDateStr = req.getParameter("empJoinDate");

        StringBuilder errors = new StringBuilder();

        if (name == null || name.trim().isEmpty()) {
            errors.append("Name is required. ");
        }

        if (email == null || !EMAIL_PATTERN.matcher(email).matches()) {
            errors.append("Invalid email format. ");
        } else if (dao.emailExists(email)) {
            errors.append("A user with this email already exists. ");
        }

        double salary = 0;
        try {
            salary = Double.parseDouble(salaryStr);
            if (salary < 0) {
                errors.append("Salary cannot be negative. ");
            }
        } catch (NumberFormatException e) {
            errors.append("Salary must be a valid number. ");
        } catch (NullPointerException e) {
            errors.append("Salary must be a valid number. ");
        }

        Date joinDate = null;
        try {
            joinDate = Date.valueOf(joinDateStr);
        } catch (Exception e) {
            errors.append("Invalid join date. ");
        }

        if (errors.length() > 0) {
            req.setAttribute("error", errors.toString());
            req.getRequestDispatcher("index.jsp").forward(req, resp);
            return;
        }

        dao.addEmployee(new Employee(0, name, email, dept, salary, joinDate));
        resp.sendRedirect("viewEmployees");
    }
}