package com.vikki.ownproject.service;


public class EmployeeResponse {

    private Long id;
    private String name;
    private String email;
    private Double salary;
    private String departmentName;

    public EmployeeResponse(
            Long id,
            String name,
            String email,
            Double salary,
            String departmentName) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.salary = salary;
        this.departmentName = departmentName;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Double getSalary() {
        return salary;
    }

    public String getDepartmentName() {
        return departmentName;
    }
}
