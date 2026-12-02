# Task 3 – Core Java: Employee Management System

## Structure
`model` contains Employee and Manager; `service` contains business logic and List/Map/Set usage; `exception` contains the custom checked exception; `Main.java` is the console menu; tests use JUnit 5.

## Run
1. Install JDK 17 and Maven.
2. Open this folder in VS Code / IntelliJ or terminal.
3. Run tests: `mvn test`
4. Run app: `mvn compile exec:java -Dexec.mainClass="com.rabtech.task3.Main"` (if the exec plugin is not available, use the IDE run button on `Main.java`).

## Concepts
Encapsulation: private fields and getters/setters. Inheritance: Manager extends Employee. Polymorphism: overridden `getRole()` and method reference `Employee::display`. Collections: ArrayList, HashMap and HashSet. Exception handling: EmployeeNotFoundException and try/catch. Unit tests: JUnit 5.
