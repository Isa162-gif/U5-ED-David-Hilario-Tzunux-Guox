module com.isaiassystems.q2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.q2 to javafx.fxml;
    exports com.isaiassystems.q2;
    exports com.isaiassystems.q2.controller;
    opens com.isaiassystems.q2.controller to javafx.fxml;
}