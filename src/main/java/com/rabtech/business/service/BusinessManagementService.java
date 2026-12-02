package com.rabtech.business.service;
import com.rabtech.business.domain.*;
import com.rabtech.business.exception.*;
import com.rabtech.business.util.CollectionUtils;
import java.util.*;
import java.util.function.Predicate;

public class BusinessManagementService {
    private final List<Employee> employees = new ArrayList<>();
    private final Set<String> skills = new HashSet<>();
    private final Map<String, Employee> employeeMap = new HashMap<>();
    private final Map<String, Department> departments = new HashMap<>();

    public void addDepartment(Department department) { departments.put(department.id(), department); }

    public void addEmployee(Employee employee) throws InvalidBusinessRuleException {
        if (employee.getSalary() <= 0) throw new InvalidBusinessRuleException("Salary must be greater than zero");
        if (employee.getDepartment() == null || !departments.containsKey(employee.getDepartment().id()))
            throw new InvalidBusinessRuleException("Employee must belong to a registered department");
        if (employeeMap.containsKey(employee.getId()))
            throw new DuplicateEmployeeException("Employee ID already exists: " + employee.getId());
        employees.add(employee);
        employeeMap.put(employee.getId(), employee);
        if (employee.getSkill() != null && !employee.getSkill().isBlank()) skills.add(employee.getSkill());
    }

    public List<Employee> getAllEmployees() { return new ArrayList<>(employees); }
    public Optional<Employee> findEmployeeById(String id) { return Optional.ofNullable(employeeMap.get(id)); }
    public List<Employee> findEmployees(Predicate<Employee> condition) {
        return CollectionUtils.filter(employees, condition);
    }
    public List<Employee> getEmployeesSortedBySalary() {
        return CollectionUtils.sort(employees, (a, b) -> Double.compare(a.getSalary(), b.getSalary()));
    }
    public Set<String> getAllSkills() { return new HashSet<>(skills); }
    public Map<String, Employee> getEmployeeMap() { return new HashMap<>(employeeMap); }
    public List<EmployeeSummary> getEmployeeSummaries() {
        return employees.stream().map(e -> new EmployeeSummary(e.getId(), e.getName(), e.getDepartment().name())).toList();
    }
}
