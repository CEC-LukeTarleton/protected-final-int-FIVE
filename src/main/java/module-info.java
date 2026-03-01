module com.techhelp {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.model to javafx.fxml;

    exports com.model;
    exports com.data;
}