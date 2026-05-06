package com.backbenchersclube.backbenchersclube.EntityClasess;


import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="users")
public class UserSignUpEntity
{
    @Id
    @Column(name="user_id")

    @GeneratedValue(strategy=GenerationType.IDENTITY ,generator="user_id")
    private int userId;

    @Column(name="user_name")
    private String userName;

    @Column(name="mobile_number")
    private String mobileNumber;


    private String email;
    private String password;


}
