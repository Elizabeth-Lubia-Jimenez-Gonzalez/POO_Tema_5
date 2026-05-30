package com.lubiasystem.menuexcepciones.controller;

import com.lubiasystem.menuexcepciones.clases.Baggage;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.ListCell;

public class BaggageController {

    @FXML
    private TextField txtName;
    @FXML
    private TextField txtWeight;
    @FXML
    private ListView<String> listBaggage;

    @FXML
    public void initialize() {
        listBaggage.setCellFactory(lv -> new ListCell<String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText(null);
                    setStyle(null);
                } else {
                    setText(item);
                    if (item.contains("Overweight")) {

                        setStyle("-fx-text-fill: red; -fx-font-weight: bold;");

                    } else {
                        setStyle(null); // Fila normal (Permitted), color por defecto
                    }
                }
            }
        });
    }
    @FXML
    void onAdd(ActionEvent event) {
        try {
            if (txtName.getText().trim().isEmpty()) {
                throw new IllegalArgumentException("The passenger name cannot be left blank.");
            }
            Baggage eq = new Baggage();
            eq.setName(txtName.getText());
            eq.setPeso(Double.parseDouble(txtWeight.getText()));

            String lineaParaLista = "Baggage: " + eq.getName() + "  |  Weight: " + eq.getPeso() + " kg" + "  |  State: " + eq.getEstado();
            listBaggage.getItems().add(lineaParaLista);
            txtName.clear();
            txtWeight.clear();
            txtName.requestFocus();
        } catch (NumberFormatException e) {

        } catch (IllegalArgumentException e) {

        }
    }
}

