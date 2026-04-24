module com.techhelp {
    requires javafx.controls;
    requires javafx.fxml;
    requires json.simple;
    requires junit;
    requires javafx.base;
    
    opens com.controllers to javafx.fxml;
    opens com.techhelp to javafx.fxml;
    opens com.model to javafx.base;
    exports com.techhelp;
}
