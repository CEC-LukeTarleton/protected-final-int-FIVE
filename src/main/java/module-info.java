module com.techhelp {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.techhelp to javafx.fxml;
    exports com.techhelp;
}
