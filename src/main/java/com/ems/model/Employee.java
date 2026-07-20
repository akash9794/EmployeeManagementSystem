package com.ems.model;

import java.sql.Date;

public class Employee {
    private int empId;
    private String empName;
    private String empEmail;
    private String empDepartment;
    private double empSalary;
    private Date empJoinDate;

    public Employee() {}

    public Employee(int empId, String empName, String empEmail,
                     String empDepartment, double empSalary, Date empJoinDate) {
        this.empId = empId;
        this.empName = empName;
        this.empEmail = empEmail;
        this.empDepartment = empDepartment;
        this.empSalary = empSalary;
        this.empJoinDate = empJoinDate;
    }

    public int getEmpId() { return empId; }
    public void setEmpId(int empId) { this.empId = empId; }

    public String getEmpName() { return empName; }
    public void setEmpName(String empName) { this.empName = empName; }

    public String getEmpEmail() { return empEmail; }
    public void setEmpEmail(String empEmail) { this.empEmail = empEmail; }

    public String getEmpDepartment() { return empDepartment; }
    public void setEmpDepartment(String empDepartment) { this.empDepartment = empDepartment; }

    public double getEmpSalary() { return empSalary; }
    public void setEmpSalary(double empSalary) { this.empSalary = empSalary; }

    public Date getEmpJoinDate() { return empJoinDate; }
    public void setEmpJoinDate(Date empJoinDate) { this.empJoinDate = empJoinDate; }
}