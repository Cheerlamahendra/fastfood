package com.backbenchersclube.backbenchersclube.Service;


import com.backbenchersclube.backbenchersclube.DTOClasses.UserSignUpDTO;
import com.backbenchersclube.backbenchersclube.EntityClasess.UserSignUpEntity;
import com.backbenchersclube.backbenchersclube.Repositories.UserSignUpRepository;
import com.backbenchersclube.backbenchersclube.ResponseClasses.UserSignUpResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class UserSignUpService
{
    @Autowired
    UserSignUpRepository userSignUpRepository;


    public UserSignUpResponse usersingUpService(UserSignUpDTO userSignUpDTO  )
    {
        UserSignUpEntity userSignUpEntity = new UserSignUpEntity();

        userSignUpEntity.setUserName(userSignUpDTO.getUserName());
        userSignUpEntity.setMobileNumber(userSignUpDTO.getMobileNumber());
        userSignUpEntity.setEmail(userSignUpDTO.getEmail());
        userSignUpEntity.setPassword(userSignUpDTO.getPassword());

        UserSignUpResponse  userSignUpResponse = new UserSignUpResponse();
        String  email = userSignUpRepository.findUsernameByEmail(userSignUpDTO.getEmail());
        if(email != null)
        {
            userSignUpResponse.setSuccess(false);
            userSignUpResponse.setMessage("User Email Already Exists please try again");

            return userSignUpResponse;
        }
        else {
            userSignUpRepository.save(userSignUpEntity);
            userSignUpResponse.setSuccess(true);
            userSignUpResponse.setMessage("User signUp Successful");
            return userSignUpResponse;
        }


    }
}
