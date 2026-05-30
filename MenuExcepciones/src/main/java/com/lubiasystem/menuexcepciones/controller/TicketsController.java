package com.lubiasystem.menuexcepciones.controller;

import com.lubiasystem.menuexcepciones.clases.Booking;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.ListCell;

public class TicketsController {
    @FXML
    private ListView<String> listTickets;
    @FXML
    private TextField txtName;
    @FXML
    private TextField txtPrice;

    @FXML
    public void initialize() {
        listTickets.setCellFactory(lv -> new ListCell<String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle(null);
                } else {
                    setText(item);
                    if (item.contains("Premium Booking")) {
                        setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
                    } else {
                        setStyle(null);
                    }
                }
            }
        });
    }
    @FXML
    void onAdd(ActionEvent event) {
        try {
            String ticketType = txtName.getText().trim();
            if (ticketType.isEmpty()) {
                throw new IllegalArgumentException("The ticket type cannot be left blank.");
            }

            double price = Double.parseDouble(txtPrice.getText().trim());
            Booking venta = new Booking();
            venta.setType(ticketType);
            venta.setPrice(price);

            String lineaParaLista = "Ticket: " + venta.getType() + " | Price: $" + venta.getPrice() + " | State: " + venta.getState();
            listTickets.getItems().add(lineaParaLista);

            txtName.clear();
            txtPrice.clear();
            txtName.requestFocus();

        } catch (NumberFormatException e) {
            showErrorAlert("Invalid Input", "Price must be a valid decimal number.");
        } catch (IllegalArgumentException e) {
            showErrorAlert("Validation Error", e.getMessage());
        }
    }
    private void showErrorAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}

