package tn.fsb.service;

import java.sql.SQLException;
import tn.fsb.*;
import tn.fsb.dao.accountdbDAO;

public class LoginPageService {

    public static String Login(String email, String password){
        return accountdbDAO.emailExistence(email) ?
                (accountdbDAO.passwordChecker(email, password) ? ""
                :"Password is wrong! click on reset password or try again")
                :"no account is linked with this email";
    }
}
