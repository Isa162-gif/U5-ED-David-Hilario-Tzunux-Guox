module com.isaiassystems.s2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.s2 to javafx.fxml;
    exports com.isaiassystems.s2;
    exports com.isaiassystems.s2.controller;
    opens com.isaiassystems.s2.controller to javafx.fxml;
}