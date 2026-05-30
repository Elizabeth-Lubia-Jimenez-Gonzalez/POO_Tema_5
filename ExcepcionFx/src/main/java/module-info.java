module com.lubiasystem.excepcionfx {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;

    opens com.lubiasystem.excepcionfx to javafx.fxml;
    opens com.lubiasystem.excepcionfx.controller to javafx.fxml;
    exports com.lubiasystem.excepcionfx;
    exports com.lubiasystem.excepcionfx.controller;
}
