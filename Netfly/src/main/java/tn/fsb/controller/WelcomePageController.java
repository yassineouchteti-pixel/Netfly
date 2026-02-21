package tn.fsb.controller;

import javafx.fxml.FXML;
import tn.fsb.App;

import java.io.IOException;

public class WelcomePageController {


    @FXML
    public void signUp() throws IOException {
        App.setRoot("CreationPage");
    }

    @FXML
    public void getStarted() throws IOException {
        App.setRoot("LoginPage");
    }
}
