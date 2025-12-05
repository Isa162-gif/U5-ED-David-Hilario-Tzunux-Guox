module com.isaiassystems.bj1 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.bj1 to javafx.fxml;
    exports com.isaiassystems.bj1;
    exports com.isaiassystems.bj1.controller;
    opens com.isaiassystems.bj1.controller to javafx.fxml;
}