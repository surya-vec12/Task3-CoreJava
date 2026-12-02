package com.rabtech.business.domain;
public class Employee extends Person {
    private double salary;
    private Department department;
    private String skill;
    public Employee(String id, String name, double salary, Department department, String skill) {
        super(id, name); this.salary = salary; this.department = department; this.skill = skill;
    }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
    public String getSkill() { return skill; }
    public void setSkill(String skill) { this.skill = skill; }
    @Override public String getRole() { return "Employee"; }
    @Override public String toString() {
        return getId() + " | " + getName() + " | " + salary + " | " +
                (department == null ? "No department" : department.name());
    }
}
