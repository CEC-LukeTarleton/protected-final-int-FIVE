module com.techhelp {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.simple;

    opens com.techhelp to javafx.fxml;
    exports com.techhelp;
}
