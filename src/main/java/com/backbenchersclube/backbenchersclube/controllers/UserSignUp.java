package com.backbenchersclube.backbenchersclube.controllers;


import com.backbenchersclube.backbenchersclube.DTOClasses.UserSignUpDTO;
import com.backbenchersclube.backbenchersclube.ResponseClasses.UserSignUpResponse;
import com.backbenchersclube.backbenchersclube.Service.UserSignUpService;
import org.apache.catalina.User;
import org.springdoc.core.service.RequestBodyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.lang.model.util.Elements;

@RestController
@CrossOrigin(origins="*")
//@CrossOrigin(origins={"http://192.168.1.106:3000","http://localhost:3000"},allowCredentials="true")
//@CrossOrigin(origins= {"${cross.origin.value}", "${cross.origin.localhost.value}"},allowCredentials = "true")
public class UserSignUp
{
    @Autowired
    UserSignUpService userSignUpService;
    @Autowired
    private RequestBodyService requestBodyBuilder;

    @PostMapping("/api/user/signup")
    public UserSignUpResponse userSignUp(@RequestBody UserSignUpDTO userSignUpDTO)
    {
        System.out.println(userSignUpDTO);

        UserSignUpResponse resp = userSignUpService.usersingUpService(userSignUpDTO) ;
        return resp;

    }




}
