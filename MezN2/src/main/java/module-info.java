module com.isaiassystems.mezn2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.mezn2 to javafx.fxml;
    exports com.isaiassystems.mezn2;
    exports com.isaiassystems.mezn2.controller;
    opens com.isaiassystems.mezn2.controller to javafx.fxml;
}