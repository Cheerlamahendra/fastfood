package com.backbenchersclube.backbenchersclube.controllers;


import com.backbenchersclube.backbenchersclube.DTOClasses.UserSiginDTO;
import com.backbenchersclube.backbenchersclube.ResponseClasses.UserSigninResponse;
import com.backbenchersclube.backbenchersclube.Service.UserSignInService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController

@CrossOrigin(origins="*")
//@CrossOrigin(origins = {"${cross.origin.value}", "${cross.origin.localhost.value}"},allowCredentials = "true")
public class UserSignin
{
    @Autowired
    UserSignInService userSignInService;

    @PostMapping("/api/user/signin")
    public UserSigninResponse userSigin(@RequestBody UserSiginDTO userSignDTO)
    {


        System.out.println(userSignDTO);
        UserSigninResponse resp = userSignInService.userSignInResponse(userSignDTO);

        return resp;


    }
}
