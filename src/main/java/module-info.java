module com.example.javafxuko {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.javafxuko to javafx.fxml;
    exports com.example.javafxuko;
}