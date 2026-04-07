module com.techhelp {
    requires javafx.controls;
    requires javafx.fxml;
    requires json.simple;
    requires junit;
    
    opens com.controllers to javafx.fxml;
    opens com.techhelp to javafx.fxml;
    exports com.techhelp;
}