module tn.fsb {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.base;
    requires java.sql;
    requires jbcrypt;
    requires MaterialFX;


    //exports tn.fsb to javafx.fxml, javafx.graphics;
    opens tn.fsb to javafx.fxml, javafx.graphics;
    opens tn.fsb.controller to javafx.fxml, javafx.graphics;

}
