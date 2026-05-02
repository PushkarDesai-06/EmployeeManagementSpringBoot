package com.bits.springbootproject.service;

import com.bits.springbootproject.entity.Department;
import com.bits.springbootproject.entity.Employee;
import com.bits.springbootproject.repository.EmployeeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EmployeeServiceTest {

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private EmployeeService employeeService;

    private Employee employee;

    @BeforeEach
    public void setup() {
        Department dept = new Department("HR");
        employee = new Employee("Bob", "Jones", "bob@example.com", dept);
        employee.setId(1L);
    }

    @Test
    public void testGetAllEmployees() {
        when(employeeRepository.findAllWithDepartments()).thenReturn(Arrays.asList(employee));
        List<Employee> result = employeeService.getAllEmployees();
        assertThat(result).hasSize(1);
        assertThat(result.get(0).getFirstName()).isEqualTo("Bob");
    }

    @Test
    public void testSaveEmployee() {
        when(employeeRepository.save(any(Employee.class))).thenReturn(employee);
        employeeService.saveEmployee(employee);
        verify(employeeRepository, times(1)).save(employee);
    }

    @Test
    public void testGetEmployeeById() {
        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));
        Employee result = employeeService.getEmployeeById(1L);
        assertThat(result).isNotNull();
        assertThat(result.getFirstName()).isEqualTo("Bob");
    }

    @Test
    public void testUpdateEmployee() {
        when(employeeRepository.save(any(Employee.class))).thenReturn(employee);
        employee.setFirstName("Bobby");
        employeeService.updateEmployee(employee);
        verify(employeeRepository, times(1)).save(employee);
    }
}
