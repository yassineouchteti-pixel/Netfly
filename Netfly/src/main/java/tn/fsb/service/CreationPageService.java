package tn.fsb.service;

import tn.fsb.dao.accountdbDAO;
import tn.fsb.model.Account;
import tn.fsb.model.User;
import tn.fsb.validators.EmailValidator;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Arrays;

public class CreationPageService {
    public static String verifyUsername(String username) throws IOException {
        if  (username == null) {
            return "Please enter a username";
        }
        else if  (username.strip().length() <= 2) {
            return "your username is too short";
        }
        else if (accountdbDAO.usernameChecker(username)) {
            return "Username is already in use";
        }
        return "";
    }

    public static String verifyEmail(String email) throws IOException {
        if  (email == null) {
            return "Please enter your email address";
        }
        else if  (!EmailValidator.isValid(email)) {
            return "The email you wrote is not valid";
        }
        else if (accountdbDAO.emailExistence(email)) {
            return "The email you type is already associated with an account";
        }
        return "";
    }
    public static String verifyPassword(String password) throws IOException {
        if  (password == null) {
            return "False";
        }
        else if  (password.strip().length() <= 8) {
            return "False";
        }
        return  "";
    }
    public static String verifyconfirmPassword(String password,String confirmPassword) throws IOException {
        if  (!confirmPassword.equals(password)) {
            return "False";
        }
        return "";
    }

    public static String verifyname(Object name) throws IOException {
        return (name.toString() == null) ? "Please enter a name"
                : (!(name instanceof String)) ? "Name should only contain letters"
                : (name.toString().length() <= 2) ? "Name is too Short" : "";
    }


    public static int createNewUserId() throws SQLException {
        return accountdbDAO.userId();
    }

    public static void addAccount(Account newAccount) {
        accountdbDAO.addToDb(newAccount);
    }

    public static void addUser(User newUser){
        accountdbDAO.addToDb(newUser);
    }


    public static String verifyLegalAge(LocalDate value) {
        return (LocalDate.now().getYear() - value.getYear() > 18) ? "Allowed" : "Not Allowed";
    }
}
