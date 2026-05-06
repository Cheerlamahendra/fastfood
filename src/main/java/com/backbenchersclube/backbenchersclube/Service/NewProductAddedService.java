package com.backbenchersclube.backbenchersclube.Service;


import com.backbenchersclube.backbenchersclube.DTOClasses.NewProductAddedDto;
import com.backbenchersclube.backbenchersclube.EntityClasess.NewProductAddedEntity;
import com.backbenchersclube.backbenchersclube.Repositories.NewProductAddedRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class NewProductAddedService
{
    @Autowired
    private NewProductAddedRepository productAddedRepository;

    public String productAddedintoDb(NewProductAddedDto productAdded, String url)
    {

        NewProductAddedEntity newProductAddedEntity = new NewProductAddedEntity();
        newProductAddedEntity.setProductName(productAdded.getProductName());
        newProductAddedEntity.setProductType(productAdded.getProductType());
        newProductAddedEntity.setProductPrice(productAdded.getProductPrice());
        newProductAddedEntity.setImageUrl(url);
        productAddedRepository.save(newProductAddedEntity);
        return "Product added successfully";
    }
}
