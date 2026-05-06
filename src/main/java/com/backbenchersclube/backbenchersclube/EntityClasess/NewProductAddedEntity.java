package com.backbenchersclube.backbenchersclube.EntityClasess;


import com.backbenchersclube.backbenchersclube.enumClasses.productVisibleStatus;
import jakarta.persistence.*;
import lombok.Data;


@Data
@Entity
@Table(name = "product")
public class NewProductAddedEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name="product_name")
    private String productName;

    @Column(name="product_type")
    private String productType;

    @Column(name="product_price")
    private Double productPrice;

    @Column(name="product_url")
    private String imageUrl;



    @Enumerated(EnumType.STRING)
    @Column(name="product_visible_status")
    private productVisibleStatus productVisibleStatus;

    @PrePersist
    public void setDefault()
    {
        this.productVisibleStatus = productVisibleStatus.notVisible;
    }


}
