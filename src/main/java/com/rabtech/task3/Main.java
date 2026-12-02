package com.rabtech.task3;

import com.rabtech.task3.exception.EmployeeNotFoundException;
import com.rabtech.task3.model.Employee;
import com.rabtech.task3.model.Manager;
import com.rabtech.task3.service.EmployeeService;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        EmployeeService service = new EmployeeService();
        service.addEmployee(new Employee(101, "Surya", 25000));
        service.addEmployee(new Manager(102, "Arun", 40000, "IT"));

        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("\\n1. List employees  2. Search by ID  3. Delete  0. Exit");
                System.out.print("Choose: ");
                if (!scanner.hasNextInt()) { System.out.println("Enter a number."); scanner.next(); continue; }
                int choice = scanner.nextInt();
                try {
                    if (choice == 0) break;
                    switch (choice) {
                        case 1 -> service.getAllEmployees().forEach(Employee::display);
                        case 2 -> {
                            System.out.print("Employee ID: ");
                            service.findById(scanner.nextInt()).display();
                        }
                        case 3 -> {
                            System.out.print("Employee ID: ");
                            System.out.println(service.deleteById(scanner.nextInt()) ? "Deleted." : "Employee not found.");
                        }
                        default -> System.out.println("Invalid choice.");
                    }
                } catch (EmployeeNotFoundException ex) {
                    System.out.println(ex.getMessage());
                }
            }
        }
    }
}
