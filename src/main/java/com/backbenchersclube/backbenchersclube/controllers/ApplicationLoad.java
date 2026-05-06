package com.backbenchersclube.backbenchersclube.controllers;


import com.backbenchersclube.backbenchersclube.DTOClasses.ApplicationLoadResponseDto;
import com.backbenchersclube.backbenchersclube.EntityClasess.NewProductAddedEntity;
import com.backbenchersclube.backbenchersclube.Service.ApplicationLoadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin(origins = {"${cross.origin.value}", "${cross.origin.localhost.value}"},allowCredentials = "true")
public class ApplicationLoad
{
    @Autowired
    private ApplicationLoadService applicationLaodService;

    @GetMapping("/api/products/loaded")
    public List<ApplicationLoadResponseDto> getAllProducts()
    {

        List<ApplicationLoadResponseDto> allProducteResponse = applicationLaodService.getAllProducts();
        return allProducteResponse;
    }

}
