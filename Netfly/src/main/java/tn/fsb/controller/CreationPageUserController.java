package tn.fsb.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import tn.fsb.App;
import tn.fsb.model.Account;
import tn.fsb.model.User;
import tn.fsb.service.CreationPageService;

import java.io.IOException;
import java.net.URL;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Date;
import java.util.ResourceBundle;

import static java.lang.Thread.sleep;

public class CreationPageUserController implements Initializable {

    ObservableList<String> nationalities = FXCollections.observableArrayList("Algerian", "Morrocan" ,
            "Tunisian", "Libian" , "French", "German", "Albanian","Lebonese","Swiss").sorted();

    @FXML
    public TextField nomField;
    @FXML
    public TextField prenomField;
    @FXML
    public ChoiceBox<String> nationalityField;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        nationalityField.setItems(nationalities);
    }

    @FXML
    public DatePicker dobField;

    static String nom = "";
    static String prenom = "";
    static LocalDate dob = null;

    public void cancelButton() throws IOException {
        App.setRoot("WelcomePage");
    };

    public void confirmButton() throws IOException, SQLException, InterruptedException {
        switch (CreationPageService.verifyname(nomField.getText())){
            case "":
                nom = nomField.getText();
                break;
            default:
                nomField.setText(CreationPageService.verifyname(nomField.getText()));
                sleep(2);
                nomField.clear();
                break;
        }
        switch (CreationPageService.verifyname(prenomField.getText())){
            case "":
                prenom = prenomField.getText();
                break;
            default:
                prenomField.setText(CreationPageService.verifyname(prenomField.getText()));
                sleep(2);
                prenomField.clear();
                break;
        }
        switch (CreationPageService.verifyLegalAge(dobField.getValue())){
            case "Allowed":
                dob = dobField.getValue();
                break;
            default:
                dob = null;
                break;
        }
        if (!(nom.isEmpty()) && !(prenom.isEmpty()) && (nationalityField.getValue() != null) && (dob != null)) {
            User newUser = new User(CreationPageService.createNewUserId(),
                    nom,prenom,LocalDate.now().getYear() -  dob.getYear()
                    ,(String) nationalityField.getValue(), dobField.getValue());
            CreationPageService.addAccount(CreationPageController.getAccount());
            CreationPageService.addUser(newUser);
            App.setRoot("Home");
        }
    }


}
