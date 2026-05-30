package com.lubiasystem.menuexcepciones.controller;

import com.lubiasystem.menuexcepciones.clases.Product;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.ListCell;

public class ProductsController {

    @FXML
    private ListView<String> listProducts;
    @FXML
    private TextField txtName;
    @FXML
    private TextField txtPrice;

    @FXML
    public void initialize() {
        listProducts.setCellFactory(lv -> new ListCell<String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle(null);
                } else {
                    setText(item);
                    if (item.contains("Premium Product")) {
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
            String productName = txtName.getText().trim();
            if (productName.isEmpty()) {
                throw new IllegalArgumentException("The product name cannot be left blank.");
            }
            double price = Double.parseDouble(txtPrice.getText().trim());

            Product producto = new Product();
            producto.setName(productName);
            producto.setPrice(price);

            String lineaParaLista = "Product: " + producto.getName() + " | Price: $" + producto.getPrice() + " | State: " + producto.getState();
            listProducts.getItems().add(lineaParaLista);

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


