package tn.fsb.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import tn.fsb.App;
import tn.fsb.service.LoginPageService;

import java.io.IOException;

public class LoginPageController {
    public TextField tfdEmail;
    public PasswordField pfdPassword;
    public Label lbErrorMessage;
    public Hyperlink reset;
    public Hyperlink create;

    @FXML
    public void Login() throws IOException {
        try{
            if (!LoginPageService.Login(tfdEmail.getText(), pfdPassword.getText()).isEmpty()){
                lbErrorMessage.setText(LoginPageService.Login(tfdEmail.getText(), pfdPassword.getText()));
                tfdEmail.clear();
                pfdPassword.clear();
            }
            else{
                App.setRoot("Home");
            }
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    @FXML
    public void Cancel() throws IOException {
        App.setRoot("WelcomePage");
    }

    @FXML
    public void Create() throws IOException {
        App.setRoot("CreationPage");
    }

    public void Reset() throws IOException {
        App.setRoot("ResetPasswordPage");
    }
}
