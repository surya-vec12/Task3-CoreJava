package com.rabtech.task3.model;

public class Manager extends Employee {
    private final String department;
    public Manager(int id, String name, double salary, String department) {
        super(id, name, salary);
        if (department == null || department.isBlank()) throw new IllegalArgumentException("Department is required");
        this.department = department;
    }
    public String getDepartment() { return department; }
    @Override public String getRole() { return "Manager - " + department; }
}
