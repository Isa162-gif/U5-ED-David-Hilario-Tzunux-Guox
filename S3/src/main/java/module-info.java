module com.isaiassystems.s3 {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.isaiassystems.s3 to javafx.fxml;
    exports com.isaiassystems.s3;
    exports com.isaiassystems.s3.controller;
    opens com.isaiassystems.s3.controller to javafx.fxml;
}