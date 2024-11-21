module io.github.campones76.rentalcarmanagementsystem {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;
    requires java.desktop;
    requires java.sql;

    opens io.github.campones76.rentalcarmanagementsystem.controller to javafx.fxml;
    exports io.github.campones76.rentalcarmanagementsystem;
}