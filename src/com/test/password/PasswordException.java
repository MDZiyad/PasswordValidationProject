package com.test.password;

// Custom exception class for password validation failures
public class PasswordException extends Exception {

    public PasswordException(String message){

        // call exception class constructor
        super(message);
    }

}
