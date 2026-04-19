module reg.com {
    requires javafx.controls;
    requires javafx.fxml;

    opens reg.com to javafx.fxml;
    exports reg.com;
}
