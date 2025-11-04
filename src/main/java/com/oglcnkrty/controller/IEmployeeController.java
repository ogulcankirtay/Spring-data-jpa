package com.oglcnkrty.controller;


import com.oglcnkrty.dto.DtoEmployee;

import java.util.List;

public interface IEmployeeController {
    public DtoEmployee getEmployeeById(Long id);
    public List<DtoEmployee> getAllEmployees();

}
