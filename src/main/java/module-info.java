module com.exemplo.exemplo2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.exemplo.exemplo2 to javafx.fxml;
    exports com.exemplo.exemplo2;
}