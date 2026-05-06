package com.backbenchersclube.backbenchersclube.controllers;


import com.backbenchersclube.backbenchersclube.DTOClasses.ProductVisibleManagementDto;
import com.backbenchersclube.backbenchersclube.ResponseClasses.ProductVisibleManagementResponseDto;
import com.backbenchersclube.backbenchersclube.Service.ProductVisibleManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = {"${cross.origin.value}", "${cross.origin.localhost.value}"},allowCredentials = "true")
public class ProductVisibleManagement
{
    @Autowired
    private ProductVisibleManagementService productVisibleManagementService;



    @PutMapping("/api/product/visible")
    public ProductVisibleManagementResponseDto getProductVisibleManagentData(@RequestBody ProductVisibleManagementDto productVisibleManagementDto)
    {
        System.out.println(productVisibleManagementDto.getProductId());
        System.out.println(productVisibleManagementDto.getVisibilityData());

        ProductVisibleManagementResponseDto response =  productVisibleManagementService.ProductVisibleStatus(productVisibleManagementDto.getProductId(),productVisibleManagementDto.getVisibilityData());

       return null;

    }

}
