package com.backbenchersclube.backbenchersclube.DTOClasses;


import lombok.Data;

@Data
public class productUpdateDTO
{

    private String productName;
    private String productType;
    private Double productPrice;
    private String productImageUrl;

}
