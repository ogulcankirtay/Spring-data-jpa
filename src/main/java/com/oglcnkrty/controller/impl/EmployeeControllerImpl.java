package com.oglcnkrty.controller.impl;

import com.oglcnkrty.controller.IEmployeeController;
import com.oglcnkrty.dto.DtoEmployee;
import com.oglcnkrty.services.IEmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/rest/api/employee")
public class EmployeeControllerImpl implements IEmployeeController {

    @Autowired
    private IEmployeeService employeeService;

    @GetMapping("/list/{id}")
    @Override
    public DtoEmployee getEmployeeById(@PathVariable(name = "id") Long id) {
        return employeeService.getEmployeeById(id);
    }

    @GetMapping("/list")
    @Override
    public List<DtoEmployee> getAllEmployees() {
        return employeeService.getAllEmployees();
    }
}
