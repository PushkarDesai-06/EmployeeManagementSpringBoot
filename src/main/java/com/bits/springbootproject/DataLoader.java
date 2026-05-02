package com.bits.springbootproject;

import com.bits.springbootproject.entity.Department;
import com.bits.springbootproject.entity.Employee;
import com.bits.springbootproject.repository.DepartmentRepository;
import com.bits.springbootproject.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class DataLoader implements CommandLineRunner {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public void run(String... args) throws Exception {
        if (departmentRepository.count() == 0) {
            Department hr = new Department("Human Resources");
            Department it = new Department("IT");
            Department finance = new Department("Finance");
            Department marketing = new Department("Marketing");
            departmentRepository.saveAll(Arrays.asList(hr, it, finance, marketing));

            Employee e1 = new Employee("John", "Doe", "john.doe@example.com", it);
            Employee e2 = new Employee("Jane", "Smith", "jane.smith@example.com", hr);
            Employee e3 = new Employee("Robert", "Johnson", "robert.j@example.com", finance);
            Employee e4 = new Employee("Emily", "Davis", "emily.d@example.com", marketing);
            Employee e5 = new Employee("Michael", "Brown", "michael.b@example.com", it);
            Employee e6 = new Employee("William", "Wilson", "william.w@example.com", hr);
            Employee e7 = new Employee("Ashley", "Moore", "ashley.m@example.com", finance);
            Employee e8 = new Employee("Brian", "Taylor", "brian.t@example.com", it);
            Employee e9 = new Employee("Jessica", "Anderson", "jessica.a@example.com", marketing);
            Employee e10 = new Employee("Thomas", "Thomas", "thomas.t@example.com", it);

            employeeRepository.saveAll(Arrays.asList(e1, e2, e3, e4, e5, e6, e7, e8, e9, e10));
        }
    }
}
