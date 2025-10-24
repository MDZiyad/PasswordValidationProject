package com.test.password;

public class TestPasswordValidation {
    public static void main(String[]args){

        ValidatePassword validator = new ValidatePassword();

        String password = "Abc123xyz";

        try{
            validator.validate(password);
        }  catch (PasswordException e){
            System.out.println("Validation failed: " + e.getMessage());
        }

        System.out.println("Password OK (>3 validation): " + validator.ifPasswordOk(password));
        System.out.println("Password OK ignore length check: " + validator.ifPasswordOk(password));
    }
}
