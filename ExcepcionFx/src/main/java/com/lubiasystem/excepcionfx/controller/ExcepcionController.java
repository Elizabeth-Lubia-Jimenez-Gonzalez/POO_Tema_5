package com.lubiasystem.excepcionfx.controller;

import com.lubiasystem.excepcionfx.clases.EmptyField;
import com.lubiasystem.excepcionfx.clases.NegativeNumber;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class ExcepcionController {
    @FXML
    private Label lblMessage;

    @FXML
    private ListView<String> listalog;

    @FXML
    private TextField txtEntrance;

    @FXML
    void onValidate(ActionEvent event) {

        try {
            String text = txtEntrance.getText().trim();
            if (text.isEmpty()) throw new EmptyField();

            int number = Integer.parseInt(text);
            if (number < 0) throw new NegativeNumber();

            lblMessage.setText("Success: " + number);
            lblMessage.setStyle("-fx.tex-fill: green;");
            listalog.getItems().add("Validate: " + number);

        } catch (EmptyField | NegativeNumber e) {
            lblMessage.setText(e.getMessage());
            lblMessage.setStyle("-fx-text-fill: red;");
            listalog.getItems().add("Excepción: " + e.getClass().getSimpleName());
        } catch (NumberFormatException e) {
            lblMessage.setText("Error: Use only whole numbers.");
            lblMessage.setStyle("-fx-text-fill: orange;");
        }
    }
    @FXML
    void onGoback(ActionEvent event) throws Exception {
        Parent root = FXMLLoader.load(getClass().getResource("/com/lubiasystem/excepcionfx/main-view.fxml"));
        Stage stage = (Stage) ((Node)event.getSource()).getScene().getWindow();
        stage.setScene(new Scene(root));
    }
}