package com.oglcnkrty.services.impl;

import com.oglcnkrty.dto.DtoAddress;
import com.oglcnkrty.dto.DtoCustomer;
import com.oglcnkrty.entities.Customer;
import com.oglcnkrty.repository.CustomerRepository;
import com.oglcnkrty.services.ICustomerService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomerServiceImpl implements ICustomerService {
    @Autowired
    private CustomerRepository customerRepository;

    public DtoCustomer getCustomerById(Long id) {
        Optional<Customer> customer = customerRepository.findById(id);
        DtoCustomer dtoCustomer = new DtoCustomer();
        DtoAddress dtoAddress = new DtoAddress();
        if (customer.isPresent()) {
            BeanUtils.copyProperties(customer.get(), dtoCustomer);
            BeanUtils.copyProperties(customer.get().getAddress(), dtoAddress);
            dtoCustomer.setAddress(dtoAddress);
            return dtoCustomer;
        } else {
            return null;
        }
    }
}
