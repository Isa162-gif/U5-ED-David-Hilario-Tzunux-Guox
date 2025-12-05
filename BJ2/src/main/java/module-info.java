module com.isaiassystems.bj2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.bj2 to javafx.fxml;
    exports com.isaiassystems.bj2;
    exports com.isaiassystems.bj2.controller;
    opens com.isaiassystems.bj2.controller to javafx.fxml;
}