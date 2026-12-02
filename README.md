# RabTech Task 3 — Core Java OOP, Collections Framework & Exception Hierarchy

Java 17 business management engine covering OOP inheritance, abstract classes, encapsulation, Java records, generic List/Set/Map collections, Streams, Lambdas, custom checked/unchecked exceptions, and JUnit 5 tests.

## Requirements

- JDK 17+
- Maven 3.8+

## Run

```bash
mvn clean compile
java -cp target/classes com.rabtech.business.Main
```

## Run tests

```bash
mvn test
```

## Structure

- `domain/`: abstract Person, Employee entity, Department and EmployeeSummary records
- `service/`: business rules and List/Set/Map management
- `util/`: reusable generic sorting and filtering methods
- `exception/`: checked InvalidBusinessRuleException and unchecked DuplicateEmployeeException
- `src/test/`: JUnit 5 test suites

## What is demonstrated?

- Encapsulation: private fields and controlled accessors in domain classes.
- Inheritance and abstraction: Employee extends abstract Person.
- Records: Department and EmployeeSummary.
- Collections: List stores employees, Set stores unique skills, Map indexes employees by ID.
- Streams/Lambdas: filtering, sorting and mapping employee data.
- Exceptions: invalid salary/department are checked business-rule errors; duplicate IDs use an unchecked exception.

Data is stored in memory and resets when the application stops. No database is required.
