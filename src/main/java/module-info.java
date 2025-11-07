module com.example.calculator_nvs {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.kordamp.bootstrapfx.core;
    requires java.desktop;

    opens com.example.calculator_nvs to javafx.fxml;
    exports com.example.calculator_nvs;
}