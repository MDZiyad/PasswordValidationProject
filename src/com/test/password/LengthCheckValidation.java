package com.test.password;

public class LengthCheckValidation implements Validator{

    @Override
    public boolean validate(String password) throws PasswordException{
        if(password.length() <=8){
            throw new PasswordException("password should be larger than 8 chars");
        }

        return true;
    }
}
