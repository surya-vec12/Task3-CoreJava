package com.rabtech.task3.model;

public class Employee {
    private final int id;
    private String name;
    private double salary;

    public Employee(int id, String name, double salary) {
        if (id <= 0) throw new IllegalArgumentException("ID must be positive");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name is required");
        if (salary < 0) throw new IllegalArgumentException("Salary cannot be negative");
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public int getId() { return id; }
    public String getName() { return name; }
    public double getSalary() { return salary; }
    public void setName(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name is required");
        this.name = name;
    }
    public void setSalary(double salary) {
        if (salary < 0) throw new IllegalArgumentException("Salary cannot be negative");
        this.salary = salary;
    }
    public String getRole() { return "Employee"; }
    public void display() {
        System.out.printf("ID: %d | Name: %s | Salary: %.2f | Role: %s%n", id, name, salary, getRole());
    }
}
