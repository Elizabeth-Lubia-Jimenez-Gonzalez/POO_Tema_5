package com.lubiasystem.menuexcepciones.controller;


import com.lubiasystem.menuexcepciones.clases.Subject;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.ListCell;

public class CreditsController {

    @FXML
    private ListView<String> listCredits;
    @FXML
    private TextField txtCredits;
    @FXML
    private TextField txtSubject;

    @FXML
    public void initialize() {
        listCredits.setCellFactory(lv -> new ListCell<String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle(null);
                } else {
                    setText(item);
                    if (item.contains("High Credit")) {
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
            String subjectName = txtSubject.getText().trim();
            if (subjectName.isEmpty()) {
                throw new IllegalArgumentException("The subject name cannot be left blank.");
            }

            int credits = Integer.parseInt(txtCredits.getText().trim());
            Subject materia = new Subject();
            materia.setName(subjectName);
            materia.setCredits(credits);

            String lineaParaLista = "Subject: " + materia.getName() + " | Credits: " + materia.getCredits() + " | State: " + materia.getState();
            listCredits.getItems().add(lineaParaLista);
            txtSubject.clear();
            txtCredits.clear();
            txtSubject.requestFocus();

        } catch (NumberFormatException e) {
            showErrorAlert("Invalid Input", "Credits must be a valid integer number.");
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



