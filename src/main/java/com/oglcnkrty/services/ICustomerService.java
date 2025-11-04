package com.oglcnkrty.services;

import com.oglcnkrty.dto.DtoCustomer;

public interface ICustomerService {
    public DtoCustomer getCustomerById(Long id);
}
