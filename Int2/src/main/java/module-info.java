module com.isaiassystems.int2 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.int2 to javafx.fxml;
    exports com.isaiassystems.int2;
    exports com.isaiassystems.int2.controller;
    opens com.isaiassystems.int2.controller to javafx.fxml;
}