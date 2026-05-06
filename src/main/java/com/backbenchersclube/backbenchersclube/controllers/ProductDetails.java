package com.backbenchersclube.backbenchersclube.controllers;


import com.backbenchersclube.backbenchersclube.DTOClasses.NewProductAddedDto;
import com.backbenchersclube.backbenchersclube.Service.ImageAddedIntoCloudinary;
import com.backbenchersclube.backbenchersclube.Service.NewProductAddedService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = {"${cross.origin.value}", "${cross.origin.localhost.value}"},allowCredentials = "true")
public class ProductDetails
{
    @Autowired
    ImageAddedIntoCloudinary imageAddedIntoCloudinary;

    @Autowired
    private NewProductAddedService newProductAddedService;

    @PostMapping("/api/new/product")
    public ResponseEntity<String> newProductAdded(@Validated @ModelAttribute NewProductAddedDto newProductDetails)
    {
        String clodinaryImageUrl =imageAddedIntoCloudinary.uploadImageCloudinary(newProductDetails.getImage());

        System.out.println(clodinaryImageUrl);

        String response = newProductAddedService.productAddedintoDb(newProductDetails, clodinaryImageUrl);

        return ResponseEntity.ok(response);


    }

}
