package com.rabtech.business;
import com.rabtech.business.domain.*;
import com.rabtech.business.service.BusinessManagementService;
import com.rabtech.business.exception.InvalidBusinessRuleException;

public class Main {
    public static void main(String[] args) {
        BusinessManagementService service = new BusinessManagementService();
        Department engineering = new Department("D01", "Engineering");
        Department hr = new Department("D02", "Human Resources");
        service.addDepartment(engineering);
        service.addDepartment(hr);
        try {
            service.addEmployee(new Employee("E101", "Anitha", 45000, engineering, "Java"));
            service.addEmployee(new Employee("E102", "Kumar", 52000, engineering, "Spring Boot"));
            service.addEmployee(new Employee("E103", "Meena", 38000, hr, "Recruitment"));
        } catch (InvalidBusinessRuleException ex) {
            System.out.println("Business rule error: " + ex.getMessage());
        }
        System.out.println("All employees:");
        service.getAllEmployees().forEach(System.out::println);
        System.out.println("\nEmployees earning above 40000:");
        service.findEmployees(e -> e.getSalary() > 40000).forEach(System.out::println);
        System.out.println("\nSorted by salary:");
        service.getEmployeesSortedBySalary().forEach(System.out::println);
        System.out.println("\nUnique skills: " + service.getAllSkills());
        System.out.println("Employee E102: " + service.findEmployeeById("E102"));
    }
}
