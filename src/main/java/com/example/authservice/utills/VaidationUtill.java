package com.example.authservice.utills;

import com.example.authservice.model.UserInfoDto;
import org.springframework.validation.annotation.Validated;

import java.util.regex.Pattern;
@Validated
public class VaidationUtill {

    public static Boolean isValidEmail(UserInfoDto userInfoDto){
        String email = userInfoDto.getEmail();
        if (email==null|| email.isEmpty()){
            return false;
        }
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        return Pattern.matches(emailRegex,email);
    }

    public static Boolean isVAlidPassword(UserInfoDto userInfoDto){
        String password = userInfoDto.getPassword();
        if(password==null || password.isEmpty()||password.length()<8){
            return false;
        }

        String upperCaseRegex = ".*[A-Z].*";
        String lowerCaseREgex = ".*[a-z].*";
        String digitRegex = ".*[0-9].*";          // At least one digit
        String specialCharRegex = ".*[!@#$%^&*].*";
        return  Pattern.matches(upperCaseRegex,password) &&
                Pattern.matches(lowerCaseREgex,password) &&
                Pattern.matches(digitRegex,password)&&
                Pattern.matches(specialCharRegex,password);
    }

    public static boolean isValidUser(UserInfoDto userInfoDto){
        return isValidEmail(userInfoDto)&&isVAlidPassword(userInfoDto);
    }

}
