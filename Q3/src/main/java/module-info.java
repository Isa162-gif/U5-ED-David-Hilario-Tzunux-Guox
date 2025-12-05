module com.isaiassystems.q3 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.q3 to javafx.fxml;
    exports com.isaiassystems.q3;
    exports com.isaiassystems.q3.controller;
    opens com.isaiassystems.q3.controller to javafx.fxml;
}