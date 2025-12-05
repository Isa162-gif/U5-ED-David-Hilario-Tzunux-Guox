module com.isaiassystems.mezn {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.mezn to javafx.fxml;
    exports com.isaiassystems.mezn;
    exports com.isaiassystems.mezn.controller;
    opens com.isaiassystems.mezn.controller to javafx.fxml;
}