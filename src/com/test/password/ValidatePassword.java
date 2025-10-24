package com.test.password;

import java.util.Arrays;
import java.util.List;

// Main logic class
public class ValidatePassword {

    private final List<Validator> validators;

    public ValidatePassword() {
        validators = Arrays.asList(
                new LengthCheckValidation(),
                new NullCheckValidation(),
                new UpperCaseValidationCheck(),
                new LowerCaseValidationCheck(),
                new NumberValidationCheck()
        );
    }


// Example 1: At least 3 rules pass
    public boolean ifPasswordOk(String password) {
        long passed = validators.stream()
                .filter(v -> {
                    try {
                        return v.validate(password);
                    } catch (PasswordException e) {
                        return false;
                    }
                })
                .count();
        return passed >= 3;
    }

    // Example 2: validate all
    public void validate(String password) throws PasswordException{
        for(Validator validator : validators){
            validator.validate(password);
        }
        System.out.println("password is valid");
    }

    //Example 3: Ignore lenght check
    public boolean ifPasswordOkIgnoreLengthCheck(String password) {
        long passed = validators.stream()
                .filter(v -> {
                    try {
                        v.validate(password);
                        return true;
                    } catch (PasswordException e) {
                        return v instanceof LengthCheckValidation ? true : false;
                    }
                })
                .count();
        return passed >= 3;
    }
}
