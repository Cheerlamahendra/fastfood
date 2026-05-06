package com.backbenchersclube.backbenchersclube.Repositories;


import com.backbenchersclube.backbenchersclube.DTOClasses.ProductVisibleManagementDto;
import com.backbenchersclube.backbenchersclube.EntityClasess.NewProductAddedEntity;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface NewProductAddedRepository extends JpaRepository<NewProductAddedEntity, Integer> {

    @Modifying
    @Transactional
    @Query(value="update product set product_visible_status=:status where  id=:Id" ,nativeQuery = true)
    public void updateProductVisibleStatus(@Param("Id") int id, @Param("status") String status);


    @Query(value="select p.product_visible_status from product p where id=:Id ",nativeQuery = true)
    public String getProductVisibilityData(@Param("Id") int id);


    @Query(value="select id from product where id=:Id" , nativeQuery = true)
    public String getUserID(@Param("Id") int id);

    @Modifying
    @Transactional
    @Query(value = "DELETE FROM product  where id =:Id", nativeQuery = true)
    public void deleteById(@Param("Id") int id);


}
