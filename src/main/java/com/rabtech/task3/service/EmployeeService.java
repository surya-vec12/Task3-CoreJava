package com.rabtech.task3.service;

import com.rabtech.task3.exception.EmployeeNotFoundException;
import com.rabtech.task3.model.Employee;
import java.util.*;

public class EmployeeService {
    private final List<Employee> employees = new ArrayList<>();
    private final Map<Integer, Employee> employeeById = new HashMap<>();
    private final Set<String> employeeNames = new HashSet<>();

    public void addEmployee(Employee employee) {
        Objects.requireNonNull(employee, "Employee cannot be null");
        if (employeeById.containsKey(employee.getId())) {
            throw new IllegalArgumentException("Employee ID already exists");
        }
        employees.add(employee);
        employeeById.put(employee.getId(), employee);
        employeeNames.add(employee.getName().toLowerCase(Locale.ROOT));
    }
    public List<Employee> getAllEmployees() {
        return Collections.unmodifiableList(employees);
    }
    public Employee findById(int id) throws EmployeeNotFoundException {
        Employee employee = employeeById.get(id);
        if (employee == null) throw new EmployeeNotFoundException(id);
        return employee;
    }
    public boolean deleteById(int id) {
        Employee employee = employeeById.remove(id);
        if (employee == null) return false;
        employees.remove(employee);
        employeeNames.remove(employee.getName().toLowerCase(Locale.ROOT));
        return true;
    }
    public Set<String> getUniqueEmployeeNames() {
        return Collections.unmodifiableSet(employeeNames);
    }
}
