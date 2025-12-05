module com.isaiassystems.bj3 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.bj3 to javafx.fxml;
    exports com.isaiassystems.bj3;
    exports com.isaiassystems.bj3.controller;
    opens com.isaiassystems.bj3.controller to javafx.fxml;
}