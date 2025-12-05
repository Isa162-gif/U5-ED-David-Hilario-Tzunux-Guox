module com.isaiassystems.mezn3 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.mezn3 to javafx.fxml;
    exports com.isaiassystems.mezn3;
    exports com.isaiassystems.mezn3.controller;
    opens com.isaiassystems.mezn3.controller to javafx.fxml;
}