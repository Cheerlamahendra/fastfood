package com.backbenchersclube.backbenchersclube.Service;


import com.backbenchersclube.backbenchersclube.DTOClasses.ApplicationLoadResponseDto;
import com.backbenchersclube.backbenchersclube.EntityClasess.NewProductAddedEntity;
import com.backbenchersclube.backbenchersclube.Repositories.NewProductAddedRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ApplicationLoadService
{
    @Autowired
    private NewProductAddedRepository newProductAddedRepository;

    public List<ApplicationLoadResponseDto>  getAllProducts()
    {
        List<NewProductAddedEntity> applicationLoadResponse = newProductAddedRepository.findAll();

        List<ApplicationLoadResponseDto> ResponseDto = new ArrayList<>();
        for(NewProductAddedEntity newProductAddedEntity : applicationLoadResponse)
        {

            ApplicationLoadResponseDto applicationLoadResponseDto = new ApplicationLoadResponseDto();
            applicationLoadResponseDto.setId(newProductAddedEntity.getId());
            applicationLoadResponseDto.setProductName(newProductAddedEntity.getProductName());
            applicationLoadResponseDto.setProductType(newProductAddedEntity.getProductType());
            applicationLoadResponseDto.setProductPrice(newProductAddedEntity.getProductPrice());
            applicationLoadResponseDto.setProductImage(newProductAddedEntity.getImageUrl());
            applicationLoadResponseDto.setProductVisibleStatus(newProductAddedEntity.getProductVisibleStatus().name());


            ResponseDto.add(applicationLoadResponseDto);

        }
        return ResponseDto;

    }

}
