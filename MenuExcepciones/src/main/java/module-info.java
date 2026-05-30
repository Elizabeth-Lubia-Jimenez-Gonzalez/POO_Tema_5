module com.lubiasystem.menuexcepciones {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.lubiasystem.menuexcepciones to javafx.fxml;
    exports com.lubiasystem.menuexcepciones;
    exports com.lubiasystem.menuexcepciones.controller;
    opens com.lubiasystem.menuexcepciones.controller to javafx.fxml;
}