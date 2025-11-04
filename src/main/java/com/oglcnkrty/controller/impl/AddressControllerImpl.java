package com.oglcnkrty.controller.impl;

import com.oglcnkrty.controller.IAddressController;
import com.oglcnkrty.dto.DtoAddress;
import com.oglcnkrty.services.IAddressService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/api/address")
public class AddressControllerImpl implements IAddressController {
    @Autowired
    private IAddressService addressService;

    @Override
    @GetMapping("/list/{id}")
    public DtoAddress getAddressById(@PathVariable(name = "id") Long id) {
        return addressService.getAddressById(id);
    }
}
