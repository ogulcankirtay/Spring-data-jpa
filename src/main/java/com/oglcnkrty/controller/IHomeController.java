package com.oglcnkrty.controller;

import com.oglcnkrty.dto.DtoHome;

public interface IHomeController {
    public DtoHome findById(Long id);
}
