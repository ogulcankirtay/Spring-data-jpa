package com.oglcnkrty.services.impl;

import com.oglcnkrty.dto.DtoDepartment;
import com.oglcnkrty.dto.DtoEmployee;
import com.oglcnkrty.entities.Employee;
import com.oglcnkrty.repository.EmployeeRepository;
import com.oglcnkrty.services.IEmployeeService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements IEmployeeService {
    @Autowired
    private EmployeeRepository employeeRepository;

    @Override
    public DtoEmployee getEmployeeById(Long id) {
        Optional<Employee> optional = employeeRepository.findById(id);
        DtoEmployee dtoEmployee = new DtoEmployee();
        DtoDepartment dtoDepartment = new DtoDepartment();
        if (optional.isPresent()) {
            Employee employee = optional.get();
            BeanUtils.copyProperties(employee, dtoDepartment);
            BeanUtils.copyProperties(dtoDepartment, employee.getDepartment());
            dtoEmployee.setDepartment(dtoDepartment);
            return dtoEmployee;
        }
        return null;
    }

    @Override
    public List<DtoEmployee> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        List<DtoEmployee> dtoEmployees = new ArrayList<>();

        if (!employees.isEmpty()) {
            for (Employee employee : employees) {
                DtoDepartment dtoDepartment = new DtoDepartment();
                DtoEmployee dtoEmployee = new DtoEmployee();
                BeanUtils.copyProperties(employee, dtoEmployee);
                BeanUtils.copyProperties(employee.getDepartment(), dtoDepartment);
                dtoEmployee.setDepartment(dtoDepartment);
                dtoEmployees.add(dtoEmployee);

            }
            return dtoEmployees;
        }
        return null;
    }
}
