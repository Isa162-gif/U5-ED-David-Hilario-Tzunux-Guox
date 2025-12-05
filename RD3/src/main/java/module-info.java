module com.isaiassystems.rd3 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.rd3 to javafx.fxml;
    exports com.isaiassystems.rd3;
    exports com.isaiassystems.rd3.controller;
    opens com.isaiassystems.rd3.controller to javafx.fxml;
}