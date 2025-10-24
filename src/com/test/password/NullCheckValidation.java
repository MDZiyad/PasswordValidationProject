package com.test.password;

public class NullCheckValidation implements Validator{
    @Override
    public boolean validate(String password) throws PasswordException{
        if(password == null){
            throw new PasswordException("Password should not be null");
        }
        return true;
    }
}
