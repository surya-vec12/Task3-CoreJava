package com.rabtech.task3.service;

import com.rabtech.task3.exception.EmployeeNotFoundException;
import com.rabtech.task3.model.Employee;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EmployeeServiceTest {
    @Test void addsAndFindsEmployee() throws Exception {
        EmployeeService service = new EmployeeService();
        service.addEmployee(new Employee(1, "Maya", 30000));
        assertEquals("Maya", service.findById(1).getName());
    }
    @Test void throwsWhenEmployeeDoesNotExist() {
        EmployeeService service = new EmployeeService();
        assertThrows(EmployeeNotFoundException.class, () -> service.findById(99));
    }
    @Test void rejectsDuplicateIds() {
        EmployeeService service = new EmployeeService();
        service.addEmployee(new Employee(1, "Maya", 30000));
        assertThrows(IllegalArgumentException.class,
            () -> service.addEmployee(new Employee(1, "Arun", 35000)));
    }
}
