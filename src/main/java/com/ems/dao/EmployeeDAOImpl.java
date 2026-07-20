package com.ems.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.ems.model.Employee;
import com.ems.util.DBConnection;

public class EmployeeDAOImpl implements EmployeeDAO {

    @Override
    public void addEmployee(Employee emp) {
        String sql = "INSERT INTO employee (emp_name, emp_email, emp_department, emp_salary, emp_join_date) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, emp.getEmpName());
            ps.setString(2, emp.getEmpEmail());
            ps.setString(3, emp.getEmpDepartment());
            ps.setDouble(4, emp.getEmpSalary());
            ps.setDate(5, emp.getEmpJoinDate());
            ps.executeUpdate();
            System.out.println("Employee added successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public Employee getEmployeeById(int empId) {
        String sql = "SELECT * FROM employee WHERE emp_id = ?";
        Employee emp = null;
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, empId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    emp = new Employee(
                        rs.getInt("emp_id"), rs.getString("emp_name"),
                        rs.getString("emp_email"), rs.getString("emp_department"),
                        rs.getDouble("emp_salary"), rs.getDate("emp_join_date")
                    );
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return emp;
    }

    @Override
    public List<Employee> getAllEmployees() {
        List<Employee> employees = new ArrayList<>();
        String sql = "SELECT * FROM employee";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                employees.add(new Employee(
                    rs.getInt("emp_id"), rs.getString("emp_name"),
                    rs.getString("emp_email"), rs.getString("emp_department"),
                    rs.getDouble("emp_salary"), rs.getDate("emp_join_date")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return employees;
    }

    @Override
    public void updateEmployee(Employee emp) {
        String sql = "UPDATE employee SET emp_name=?, emp_email=?, emp_department=?, emp_salary=?, emp_join_date=? WHERE emp_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, emp.getEmpName());
            ps.setString(2, emp.getEmpEmail());
            ps.setString(3, emp.getEmpDepartment());
            ps.setDouble(4, emp.getEmpSalary());
            ps.setDate(5, emp.getEmpJoinDate());
            ps.setInt(6, emp.getEmpId());
            ps.executeUpdate();
            System.out.println("Employee updated successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public void deleteEmployee(int empId) {
        String sql = "DELETE FROM employee WHERE emp_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, empId);
            ps.executeUpdate();
            System.out.println("Employee deleted successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public boolean emailExists(String email) {
        String sql = "SELECT COUNT(*) FROM employee WHERE emp_email = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}