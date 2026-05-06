package com.backbenchersclube.backbenchersclube.Service;


import com.backbenchersclube.backbenchersclube.ResponseClasses.ProductVisibleManagementResponseDto;
import com.backbenchersclube.backbenchersclube.Repositories.NewProductAddedRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductVisibleManagementService
{
//    public String ProductVisibleManagementData(ProductVisibleManagementDto productVisibleManagementDto )
//    {
//      // ProductVisibleManagementDto productVisibleManagementDto = new ProductVisibleManagementDto();
//
//
//
//        //return "" ;
//
//
//    }
    @Autowired
    private NewProductAddedRepository productAddedRepository;

    public  ProductVisibleManagementResponseDto ProductVisibleStatus(int productId, String visibility)
    {
        productAddedRepository.updateProductVisibleStatus(productId, visibility);
        System.out.println("productId: " + productId + " visibility: " + visibility);
       String status = productAddedRepository .getProductVisibilityData(productId);
        ProductVisibleManagementResponseDto responseDto = new ProductVisibleManagementResponseDto();
        responseDto.setProductId(productId);
        responseDto.setVisibilityData(status);




        return  responseDto;
    }

}
