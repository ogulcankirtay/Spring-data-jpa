package com.oglcnkrty.controller.impl;

import com.oglcnkrty.controller.IHomeController;
import com.oglcnkrty.dto.DtoHome;
import com.oglcnkrty.services.IHomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/api/home")
public class HomeControllerImpl implements IHomeController {
    @Autowired
    private IHomeService homeService;

    @GetMapping("/list/{id}")
    @Override
    public DtoHome findById(@PathVariable(name = "id") Long id) {
        return homeService.findById(id);
    }
}
