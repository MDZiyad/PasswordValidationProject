package com.test.password;

public class LowerCaseValidationCheck implements Validator{

    @Override
    public boolean validate(String password) throws PasswordException {

        if(!password.matches(".*[a-z].*")){
            throw new PasswordException("Password should have one lowercase letter at least");
        }
        return true;
    }
}
