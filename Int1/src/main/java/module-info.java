module com.isaiassystems.int1 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.int1 to javafx.fxml;
    exports com.isaiassystems.int1;
    exports com.isaiassystems.int1.controller;
    opens com.isaiassystems.int1.controller to javafx.fxml;
}