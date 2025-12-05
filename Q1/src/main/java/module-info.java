module com.isaiassystems.q1 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.q1 to javafx.fxml;
    exports com.isaiassystems.q1;
    exports com.isaiassystems.q1.controller;
    opens com.isaiassystems.q1.controller to javafx.fxml;
}