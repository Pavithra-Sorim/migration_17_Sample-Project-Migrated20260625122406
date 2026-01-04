package com.example.employeemanagement;

import java.util.List;

public class MainApp {

    public static void main(String[] args) {

        List<Employee> employees = EmployeeService.getSampleEmployees();

        System.out.println("All Employees:");
        employees.forEach(System.out::println);

        System.out.println("\nIT Department Employees:");
        EmployeeService.filterByDepartment(employees, "IT")
                .forEach(System.out::println);

        System.out.println("\nHighest Paid Employee:");
        EmployeeService.getHighestPaidEmployee(employees)
                .ifPresent(System.out::println);

        System.out.println("\nAverage Salary:");
        System.out.println(EmployeeService.getAverageSalary(employees));
    }
}
