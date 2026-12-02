package com.rabtech.business.service;
import com.rabtech.business.domain.*;
import com.rabtech.business.exception.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

class BusinessManagementServiceTest {
    private BusinessManagementService service;
    private Department engineering;
    @BeforeEach void setUp() {
        service = new BusinessManagementService();
        engineering = new Department("D01", "Engineering");
        service.addDepartment(engineering);
    }
    @Test void addsEmployeeToCollections() throws Exception {
        service.addEmployee(new Employee("E01", "Arun", 30000, engineering, "Java"));
        assertEquals(1, service.getAllEmployees().size());
        assertTrue(service.findEmployeeById("E01").isPresent());
        assertTrue(service.getAllSkills().contains("Java"));
    }
    @Test void rejectsNonPositiveSalary() {
        assertThrows(InvalidBusinessRuleException.class,
            () -> service.addEmployee(new Employee("E02", "Bala", 0, engineering, "SQL")));
    }
    @Test void rejectsUnregisteredDepartment() {
        Department unknown = new Department("D99", "Unknown");
        assertThrows(InvalidBusinessRuleException.class,
            () -> service.addEmployee(new Employee("E03", "Charan", 25000, unknown, "Java")));
    }
    @Test void rejectsDuplicateEmployeeId() throws Exception {
        service.addEmployee(new Employee("E04", "Divya", 35000, engineering, "Java"));
        assertThrows(DuplicateEmployeeException.class,
            () -> service.addEmployee(new Employee("E04", "Divya Two", 40000, engineering, "Python")));
    }
    @Test void filtersEmployeesBySalary() throws Exception {
        service.addEmployee(new Employee("E05", "Ezhil", 25000, engineering, "Java"));
        service.addEmployee(new Employee("E06", "Farah", 50000, engineering, "Python"));
        assertEquals(1, service.findEmployees(e -> e.getSalary() > 40000).size());
    }
}
