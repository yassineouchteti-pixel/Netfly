package tn.fsb.controller;

import io.github.palexdev.materialfx.controls.MFXPasswordField;
import io.github.palexdev.materialfx.controls.MFXTextField;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import tn.fsb.App;
import tn.fsb.PasswordManager;
import tn.fsb.service.PasswordResetPageService;

import java.io.IOException;
import java.time.LocalDate;

public class PasswordResetPageController {

    @FXML
    public MFXTextField emailField;
    @FXML
    public MFXPasswordField resetField;
    @FXML
    public MFXPasswordField confirmField;
    @FXML
    public Label errorLabel;


    public void cancel() throws IOException {
        App.setRoot("LoginPage");
    }

    public void confirm() throws IOException {
        String newPassword = "";
        String email = "";

        switch (PasswordResetPageService.verifyEmail(emailField.getText())) {
            case "":
                email = emailField.getText();
                break;
            default:
                errorLabel.setText(PasswordResetPageService.verifyEmail(emailField.getText()));
                emailField.clear();
                break;
        }
        switch(PasswordResetPageService.verifyPassword(confirmField.getText())) {
            case "":
                newPassword = confirmField.getText();
                switch(PasswordResetPageService.verifyconfirmPassword(newPassword,resetField.getText())) {
                    case "":
                        break;
                    default:
                        errorLabel.setText(PasswordResetPageService.verifyPassword(confirmField.getText()));
                        resetField.clear();
                        break;
                }
                break;
            default:
                errorLabel.setText(PasswordResetPageService.verifyPassword(confirmField.getText()));
                confirmField.clear();
                resetField.clear();
                break;
        }
        if (!(newPassword.isEmpty()) && !(email.isEmpty())) {
            newPassword = PasswordManager.hashPassword(newPassword);
            PasswordResetPageService.changePassword(email, newPassword);
            App.setRoot("LoginPage");
        }

    }






}
