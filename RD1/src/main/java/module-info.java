module com.isaiassystems.rd1 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.rd1 to javafx.fxml;
    exports com.isaiassystems.rd1;
    exports com.isaiassystems.rd1.controller;
    opens com.isaiassystems.rd1.controller to javafx.fxml;
}