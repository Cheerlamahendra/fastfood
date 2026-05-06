package com.backbenchersclube.backbenchersclube.ResponseClasses;


import lombok.Data;

@Data
public class UserSigninResponse
{
    private boolean success;
    private String message;
    private String userName;
}
