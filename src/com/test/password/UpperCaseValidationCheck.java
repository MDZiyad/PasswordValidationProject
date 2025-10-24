package com.test.password;

public class UpperCaseValidationCheck implements Validator {

    @Override
    public boolean validate(String password) throws PasswordException {

         if(!password.matches(".*[A-Z].*")){
             throw new PasswordException("Password should have one uppercase letter at least");
         }
        return true;
    }
}
