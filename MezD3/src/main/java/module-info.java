module com.isaiassystems.mezd3 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.mezd3 to javafx.fxml;
    exports com.isaiassystems.mezd3;
    exports com.isaiassystems.mezd3.controller;
    opens com.isaiassystems.mezd3.controller to javafx.fxml;
}