module com.isaiassystems.int3 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.int3 to javafx.fxml;
    exports com.isaiassystems.int3;
    exports com.isaiassystems.int3.controller;
    opens com.isaiassystems.int3.controller to javafx.fxml;
}