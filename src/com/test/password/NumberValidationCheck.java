package com.test.password;

public class NumberValidationCheck implements Validator{

    @Override
    public boolean validate(String password) throws PasswordException {

        if(!password.matches(".*\\a.*")){
            throw new PasswordException("Password should have one number at least");
        }
        return true;
    }

}
