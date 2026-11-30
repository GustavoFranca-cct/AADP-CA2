package com.leafbug.model;



public class Employee {
    private final String name;
    private final String managerType;
    private final String department;
    private final String gender;
    private final String email;
    private final Float salary;
    private final String position;
    private final String company;

    public Employee(String name, String gender, String email, Float salary, String department, String position, String managerType, String company) {
        this.name = name;
        this.gender = gender;
        this.email = email;
        this.salary = salary;
        this.managerType = managerType;
        this.department = department;
        this.position = position;
        this.company = company;
    }




    // Getters
    public String getName() {
        return name;
    }
    public String getManagerType() {
        return managerType;
    }
    public String getDepartment() {
        return department;
    }
    public String getGender() { return gender; }
    public String getEmail() { return email; }
    public Float getSalary() { return salary; }
    public String getPosition() { return position; }
    public String getCompany() { return company; }

}
