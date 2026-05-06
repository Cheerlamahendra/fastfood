package com.backbenchersclube.backbenchersclube.DTOClasses;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class ApplicationLoadResponseDto
{
    private int id;
    private String productName;
    private String productType;
    private double productPrice;
    private String productImage;
    private String productVisibleStatus;


}
