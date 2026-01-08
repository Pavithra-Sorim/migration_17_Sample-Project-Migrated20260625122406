package com.example.employeemanagement;

import java.util.List;

public class MainApp {

    public static void main(String[] args) {

        List<Employee> employees = EmployeeService.getSampleEmployees();

        System.out.println // TODO: Consider using a logging framework like SLF4J("All Employees:");
        employees.forEach(System.out::println);

        System.out.println // TODO: Consider using a logging framework like SLF4J("\nIT Department Employees:");
        EmployeeService.filterByDepartment(employees, "IT")
                .forEach(System.out::println);

        System.out.println // TODO: Consider using a logging framework like SLF4J("\nHighest Paid Employee:");
        EmployeeService.getHighestPaidEmployee(employees)
                .ifPresent(System.out::println);

        System.out.println // TODO: Consider using a logging framework like SLF4J("\nAverage Salary:");
        System.out.println // TODO: Consider using a logging framework like SLF4J(EmployeeService.getAverageSalary(employees));
    }
}
