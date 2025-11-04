package com.oglcnkrty.services.impl;

import com.oglcnkrty.dto.DtoAddress;
import com.oglcnkrty.dto.DtoCustomer;
import com.oglcnkrty.entities.Address;
import com.oglcnkrty.repository.AddressRepository;
import com.oglcnkrty.services.IAddressService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AddressServiceImpl implements IAddressService {
    @Autowired
    private AddressRepository addressRepository;

    @Override
    public DtoAddress getAddressById(Long id) {
        Optional<Address> address = addressRepository.findById(id);
        DtoAddress dtoAddress = new DtoAddress();
        DtoCustomer dtoCustomer = new DtoCustomer();
        if (address.isPresent()) {
            BeanUtils.copyProperties(address.get(), dtoAddress);
            BeanUtils.copyProperties(address.get().getCustomer(), dtoCustomer);
            dtoAddress.setCustomer(dtoCustomer);
            return dtoAddress;
        }
        return null;
    }
}
