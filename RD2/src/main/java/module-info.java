module com.isaiassystems.rd2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.rd2 to javafx.fxml;
    exports com.isaiassystems.rd2;
    exports com.isaiassystems.rd2.controller;
    opens com.isaiassystems.rd2.controller to javafx.fxml;
}