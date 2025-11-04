package com.oglcnkrty.services;

import com.oglcnkrty.dto.DtoHome;
import com.oglcnkrty.entities.Home;
import org.springframework.stereotype.Service;


public interface IHomeService {
    public DtoHome findById(Long id);
}
