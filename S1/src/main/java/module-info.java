module com.isaiassystems.s1 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.s1 to javafx.fxml;
    exports com.isaiassystems.s1;
    exports com.isaiassystems.s1.controller;
    opens com.isaiassystems.s1.controller to javafx.fxml;
}