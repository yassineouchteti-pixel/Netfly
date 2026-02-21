package tn.fsb.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import tn.fsb.App;
import tn.fsb.PasswordManager;
import tn.fsb.model.Account;
import tn.fsb.model.User;
import tn.fsb.service.CreationPageService;

import java.io.IOException;
import java.net.URL;
import java.sql.Date;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ResourceBundle;

import static java.lang.Thread.sleep;

public class CreationPageController  {



     @FXML
     public TextField usernameField;
     @FXML
     public PasswordField passwordField;
     @FXML
     public TextField emailField;
     @FXML
     public PasswordField verifypwdField;



     static String email = "";
     static String password = "";
     static String username = "";

     private static Account account;

    public static Account getAccount() {
        return account;
    }

    public static void setAccount(Account acc) {
        account = acc;
    }

    public void cancelButton() throws IOException {
         App.setRoot("WelcomePage");
    };

    public void continueButton() throws IOException, SQLException, InterruptedException {
         switch (CreationPageService.verifyUsername(usernameField.getText())){
             case "":
                 username = usernameField.getText();
                 break;
             default:
                usernameField.setText(CreationPageService.verifyUsername(usernameField.getText()));

                break;
         }
         switch (CreationPageService.verifyEmail(emailField.getText())){
             case "":
                 email = emailField.getText();
                 break;
             default:
                 emailField.setText(CreationPageService.verifyEmail(emailField.getText()));
                 break;
         }
         switch (CreationPageService.verifyPassword(passwordField.getText())){
             case "":
                 password = PasswordManager.hashPassword(passwordField.getText());
                 break;
             default:
                 passwordField.clear();
                 break;
         }
         switch (CreationPageService.verifyconfirmPassword(passwordField.getText(),verifypwdField.getText())){
             case "":
                 break;
             default:
                 passwordField.clear();
                 break;
         }
         if (!(email.isEmpty()) && !(password.isEmpty()) && !(username.isEmpty()) ){
             setAccount(new Account(email,password,username, CreationPageService.createNewUserId()));
             App.setRoot("UserCreationPage");

         }

     }




}
