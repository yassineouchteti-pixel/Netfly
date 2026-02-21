package tn.fsb.service;

import tn.fsb.dao.accountdbDAO;
import tn.fsb.validators.EmailValidator;

import java.io.IOException;
import java.util.Arrays;

public class PasswordResetPageService {

    public static String verifyPassword(String password) throws IOException {
        if (password == null) {
            return "False";
        } else if (password.strip().length() <= 8) {
            return "False";
        }
        return "";
    }

    public static String verifyconfirmPassword(String password, String confirmPassword) throws IOException {
        if (!confirmPassword.equals(password)) {
            return "False";
        }
        return "";
    }

    public static String verifyEmail(String email) throws IOException {
        return (email == null) ? "Please enter your email address" :
                !EmailValidator.isValid(email)
                        ? "The email you wrote is not valid" : (accountdbDAO.emailExistence(email)) ?
                         "": "The email you typed is not associated with an account";
    }

    public static void changePassword(String email, String newPassword) {
        accountdbDAO.changePassword(email, newPassword);
    }
}
