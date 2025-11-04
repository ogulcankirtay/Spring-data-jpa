package com.oglcnkrty.controller;

import com.oglcnkrty.dto.DtoAddress;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

public interface  IAddressController  {
    public DtoAddress getAddressById(Long id);
}
