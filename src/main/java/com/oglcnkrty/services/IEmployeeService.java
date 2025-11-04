package com.oglcnkrty.services;

import com.oglcnkrty.dto.DtoEmployee;

import java.util.List;

public interface IEmployeeService {
    public DtoEmployee getEmployeeById(Long id);

    public List<DtoEmployee> getAllEmployees();
}
