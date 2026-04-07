package org.example.sss3.controller;

import org.example.sss3.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;
import java.util.List;

@Controller
public class EmployeeController {
    @GetMapping("/employees")
    public String showEmployees(Model model){
        List<Employee> employees = Arrays.asList(
                new Employee(1,"Le Tien Duc","IT",12000),
                new Employee(2,"Phung Van Vuong","IT",80000),
                new Employee(3,"Vu bui","IT",15000)
        );
        model.addAllAttributes(employees);
        return "employee_list";
    }
}
