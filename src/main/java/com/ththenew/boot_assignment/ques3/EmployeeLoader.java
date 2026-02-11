package com.ththenew.boot_assignment.ques3;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.List;



@Component
public class EmployeeLoader {

    List<Employee> employeeList = List.of(
            new Employee(1L, "Rahul", "Developer"),
            new Employee(2L, "Anita", "Manager"),
            new Employee(3L, "Karan", "Tester")
    );

    private final EmployeeRepository employeeRepository;

    public EmployeeLoader(EmployeeRepository employeeRepository) {
        this.employeeRepository = employeeRepository;
    }

    @PostConstruct
    public void load() {
        employeeRepository.saveAll(employeeList);
    }
}
