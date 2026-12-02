package com.leafbug.model;

public class EmployeeNode {
    Employee employee;
    EmployeeNode left;
    EmployeeNode right;

    public EmployeeNode(Employee employee) {
        this.employee = employee;
    }

    public Employee getEmployee() {
        return employee;
    }

    public EmployeeNode getLeft() {
        return left;
    }

    public EmployeeNode getRight() {
        return right;
    }
}
