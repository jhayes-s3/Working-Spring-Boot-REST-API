package com.jms.mavendemo2.controller;


import com.jms.mavendemo2.model.Employee;
import com.jms.mavendemo2.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class HRSController {

    @Autowired
    private EmployeeRepository employeeRepository;

    @PostMapping("/add")
    public String addEmployee(@RequestParam String first, @RequestParam String last) {
        Employee employee = new Employee();
        employee.setFirstName(first);
        employee.setLastName(last);
        employeeRepository.save(employee);
        return "Added new Employee to repo!";
    }

    @GetMapping("/list")
    public Iterable<Employee> getEmployees() {
        return employeeRepository.findAll();
    }

    @GetMapping("/find/{id}")
    public Employee findEmployeeById(@PathVariable Integer id) {
        return employeeRepository.findEmployeeById(id);
    }
}
