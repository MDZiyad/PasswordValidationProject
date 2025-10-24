package com.test.password;

@FunctionalInterface
public interface Validator {

    boolean validate(String password) throws PasswordException;
}
