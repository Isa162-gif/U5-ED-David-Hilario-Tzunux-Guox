module com.isaiassystems.mezd {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.mezd to javafx.fxml;
    exports com.isaiassystems.mezd;
    exports com.isaiassystems.mezd.controller;
    opens com.isaiassystems.mezd.controller to javafx.fxml;
}