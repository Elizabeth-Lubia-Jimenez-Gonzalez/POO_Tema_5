package com.lubiasystem.menuexcepciones.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Alert;
import java.io.IOException;

public class MenuController {
    @FXML
    void onBaggageControl(ActionEvent event) {
        cargarVentana("baggage-view.fxml", "Baggage Control");
    }
    @FXML
    void onCreditRegistry(ActionEvent event) {
        cargarVentana("credits-view.fxml", "Course Credit Registration");
    }
    @FXML
    void onProductInventory(ActionEvent event) {
        cargarVentana("products-view.fxml","Product Inventory");
    }
    @FXML
    void onStudentRegistration(ActionEvent event) {
        cargarVentana("Student-view.fxml", "Student Registration");
    }
    @FXML
    void onTicketSales(ActionEvent event) {
        cargarVentana("tickets-view.fxml", "Ticket Sales");
    }

    private void cargarVentana(String fxmlArchivo, String titulo) {
        try {
            String rutaAbsoluta = "/com/lubiasystem/menuexcepciones/" + fxmlArchivo;
            FXMLLoader loader = new FXMLLoader(getClass().getResource(rutaAbsoluta));
            Parent root = loader.load();

            Stage stage = new Stage();
            stage.setTitle(titulo);
            stage.setScene(new Scene(root));
            stage.show();

        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("System Error");
            alert.setHeaderText("The window could not be opened");
            alert.setContentText("Make sure the file " + fxmlArchivo + " be on the right path.");
            alert.showAndWait();
            e.printStackTrace();
        }
    }
}


