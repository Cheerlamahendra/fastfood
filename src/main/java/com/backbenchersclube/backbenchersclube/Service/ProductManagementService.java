package com.backbenchersclube.backbenchersclube.Service;

import com.backbenchersclube.backbenchersclube.DTOClasses.productUpdateDTO;
import com.backbenchersclube.backbenchersclube.EntityClasess.NewProductAddedEntity;
import com.backbenchersclube.backbenchersclube.Repositories.NewProductAddedRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class ProductManagementService
{
    @Autowired
    NewProductAddedRepository productAddedRepository;

    //update operation
    public String productUpdate(int id ,productUpdateDTO productUpdate)
    {
        NewProductAddedEntity  update = new NewProductAddedEntity();
        String productExist = productAddedRepository.getUserID(id);
        if(productExist.isEmpty())
        {
            return "product not found";

        }
        else {
            update.setId(id);
            update.setProductName(productUpdate.getProductName());
            update.setProductType(productUpdate.getProductType());
            update.setProductPrice(productUpdate.getProductPrice());
            update.setImageUrl(productUpdate.getProductImageUrl());

            productAddedRepository.save(update);

            return "product updated successfully";

        }



    }

    //delete operation
    public String productDelete(int id)
    {
        productAddedRepository.deleteById(id);
        return "product deleted successfully";

    }
}
