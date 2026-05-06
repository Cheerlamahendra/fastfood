package com.backbenchersclube.backbenchersclube.controllers;


import com.backbenchersclube.backbenchersclube.DTOClasses.productUpdateDTO;
import com.backbenchersclube.backbenchersclube.Service.ProductManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = {"${cross.origin.value}", "${cross.origin.localhost.value}"},allowCredentials = "true",
        allowedHeaders = "*")
public class productManagement
{
    @Autowired
    ProductManagementService productManagementService;

    //update
    @PostMapping("/api/product/upadte/{id}")
    public String productUpdate(@PathVariable("id") int id, @RequestBody productUpdateDTO productUpdate)
    {

        String response = productManagementService.productUpdate(id, productUpdate);

        return response;
    }

    //delete
    @DeleteMapping("/api/product/delete/{id}")
    public String productDelete(@PathVariable int id)
    {
        System.out.println(id);
        String response = productManagementService.productDelete(id);

        return response;
    }





}
