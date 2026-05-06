package com.backbenchersclube.backbenchersclube.DTOClasses;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class NewProductAddedDto
{
    private String productName;
    private String productType;
    private double productPrice;
    private MultipartFile image;

}
