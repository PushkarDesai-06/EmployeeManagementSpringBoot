package com.bits.springbootproject.controller;

import com.bits.springbootproject.entity.Employee;
import com.bits.springbootproject.service.DepartmentService;
import com.bits.springbootproject.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @Autowired
    private DepartmentService departmentService;

    // Read Operation
    @GetMapping("/")
    public String viewHomePage(Model model) {
        model.addAttribute("listEmployees", employeeService.getAllEmployees());
        return "index";
    }

    // Create Operation - Show Form
    @GetMapping("/showNewEmployeeForm")
    public String showNewEmployeeForm(Model model) {
        Employee employee = new Employee();
        model.addAttribute("employee", employee);
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "new_employee";
    }

    // Create Operation - Save Entity
    @PostMapping("/saveEmployee")
    public String saveEmployee(@ModelAttribute("employee") Employee employee, Model model) {
        try {
            employeeService.saveEmployee(employee);
            return "redirect:/";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("error", "Integrity Violation: Email might already exist.");
            model.addAttribute("departments", departmentService.getAllDepartments());
            return "new_employee";
        } catch (Exception e) {
            model.addAttribute("error", "Error saving employee: " + e.getMessage());
            model.addAttribute("departments", departmentService.getAllDepartments());
            return "new_employee";
        }
    }

    // Update Operation - Show Form
    @GetMapping("/showFormForUpdate/{id}")
    public String showFormForUpdate(@PathVariable(value = "id") long id, Model model) {
        Employee employee = employeeService.getEmployeeById(id);
        model.addAttribute("employee", employee);
        model.addAttribute("departments", departmentService.getAllDepartments());
        return "update_employee";
    }

    // Update Operation - Save Updated Data
    @PostMapping("/updateEmployee")
    public String updateEmployee(@ModelAttribute("employee") Employee employee, Model model) {
        try {
            employeeService.updateEmployee(employee);
            return "redirect:/";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("error", "Integrity Violation: Email might already exist.");
            model.addAttribute("departments", departmentService.getAllDepartments());
            return "update_employee";
        } catch (Exception e) {
            model.addAttribute("error", "Error updating employee: " + e.getMessage());
            model.addAttribute("departments", departmentService.getAllDepartments());
            return "update_employee";
        }
    }
}
