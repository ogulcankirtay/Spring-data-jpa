package com.oglcnkrty.controller.impl;

import com.oglcnkrty.configration.DataSource;
import com.oglcnkrty.configration.GlobalProperties;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("rest/api/property")
public class PropertySourceController {
    @Autowired
    private GlobalProperties globalProperties;

    @GetMapping("/datasource")
    public DataSource getDataSource() {
        DataSource dataSource = new DataSource();
        dataSource.setUrl(globalProperties.getUrl());
        dataSource.setPassword(globalProperties.getPassword());
        dataSource.setUsername(globalProperties.getUsername());
        return dataSource;
    }

}
