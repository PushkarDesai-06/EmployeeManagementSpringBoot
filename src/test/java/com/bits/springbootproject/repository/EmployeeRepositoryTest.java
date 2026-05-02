package com.bits.springbootproject.repository;

import com.bits.springbootproject.entity.Department;
import com.bits.springbootproject.entity.Employee;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class EmployeeRepositoryTest {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Test
    public void testFindAllWithDepartments() {
        Department dept = new Department("Engineering");
        departmentRepository.save(dept);

        Employee emp = new Employee("Alice", "Smith", "alice@example.com", dept);
        employeeRepository.save(emp);

        List<Employee> employees = employeeRepository.findAllWithDepartments();
        
        assertThat(employees).isNotEmpty();
        assertThat(employees.get(0).getDepartment()).isNotNull();
        assertThat(employees.get(0).getDepartment().getName()).isEqualTo("Engineering");
    }
}
