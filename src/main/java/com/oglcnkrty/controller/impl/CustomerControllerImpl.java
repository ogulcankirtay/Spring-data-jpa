package com.oglcnkrty.controller.impl;

import com.oglcnkrty.controller.ICustomerController;
import com.oglcnkrty.dto.DtoCustomer;
import com.oglcnkrty.services.ICustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/api/customer")
public class CustomerControllerImpl implements ICustomerController {

    @Autowired
    private ICustomerService customerService;

    @GetMapping("/list/{id}")
    public DtoCustomer getDtoCustomerById(@PathVariable Long id) {
        return customerService.getCustomerById(id);
    }
}
