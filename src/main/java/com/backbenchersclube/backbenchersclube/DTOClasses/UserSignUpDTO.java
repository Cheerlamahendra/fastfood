package com.backbenchersclube.backbenchersclube.DTOClasses;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class UserSignUpDTO
{
    @NotNull
    private String userName;
    @NotNull
    private String mobileNumber;
    @NotNull
    @Email
    private String email;
    @NotNull
    //@Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$\n" ,message="Minimum 8 characters,At least 1 uppercase,At least 1 lowercase,At least 1 number,At least 1 special character")
    private String password;

    private String confirmPassword;


}
