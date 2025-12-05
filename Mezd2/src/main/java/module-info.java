module com.isaiassystems.mezd2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.mezd2 to javafx.fxml;
    exports com.isaiassystems.mezd2;
    exports com.isaiassystems.mezd2.controller;
    opens com.isaiassystems.mezd2.controller to javafx.fxml;
}