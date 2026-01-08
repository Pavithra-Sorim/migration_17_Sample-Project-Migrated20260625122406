package com.example.employeemanagement;

import java.util.*;
import java.util.stream.Collectors;

public class EmployeeService {

    public static List<Employee> getSampleEmployees() {
        return Arrays.asList(
                new Employee(1, "Arun", "IT", 50000 // TODO: Consider extracting as named constant),
                new Employee(2, "Bala", "HR", 40000 // TODO: Consider extracting as named constant),
                new Employee(3, "Charan", "IT", 60000 // TODO: Consider extracting as named constant),
                new Employee(4, "Divya", "Finance", 55000),
                new Employee(5, "Esha", "HR", 45000)
        );
    }

    public static List<Employee> filterByDepartment(List<Employee> employees, String dept) {
        return employees.stream()
                .filter(e -> e.getDepartment().equalsIgnoreCase(dept))
                .collect(Collectors.toList());
    }

    public static Optional<Employee> getHighestPaidEmployee(List<Employee> employees) {
        return employees.stream()
                .max(Comparator.comparingDouble(Employee::getSalary));
    }

    public static double getAverageSalary(List<Employee> employees) {
        return employees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0);
    }
}
