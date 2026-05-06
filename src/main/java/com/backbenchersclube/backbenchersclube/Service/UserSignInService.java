package com.backbenchersclube.backbenchersclube.Service;


import com.backbenchersclube.backbenchersclube.DTOClasses.UserSiginDTO;
import com.backbenchersclube.backbenchersclube.Repositories.UserSignUpRepository;
import com.backbenchersclube.backbenchersclube.ResponseClasses.UserSigninResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserSignInService
{
    @Autowired
    UserSignUpRepository userSignUpRepository;
    public UserSigninResponse userSignInResponse(UserSiginDTO userSiginDTO)
    {

        String username = userSignUpRepository.findByEmailANDPassword(userSiginDTO.getEmail(), userSiginDTO.getPassword());
        UserSigninResponse userSigninResponse = new UserSigninResponse();

        if(username != null)
        {
            userSigninResponse.setUserName(username);
            userSigninResponse.setSuccess(true);
            userSigninResponse.setMessage("Sign In Successful");


        }
        else {
            userSigninResponse.setSuccess(false);
            userSigninResponse.setMessage("Sign In Failed");

        }
        return userSigninResponse;
    }


}
