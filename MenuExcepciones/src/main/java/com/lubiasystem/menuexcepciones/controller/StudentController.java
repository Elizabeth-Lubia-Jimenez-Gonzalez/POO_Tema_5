package com.lubiasystem.menuexcepciones.controller;

import com.lubiasystem.menuexcepciones.clases.Student;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.control.ListCell;

public class StudentController {

    @FXML
    private ListView<String> listStudents;
    @FXML
    private TextField txtAge;
    @FXML
    private TextField txtName;

    @FXML
    public void initialize() {
        listStudents.setCellFactory(lv -> new ListCell<String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setStyle(null);
                } else {
                    setText(item);
                    if (item.contains("Senior Student")) {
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
            String studentName = txtName.getText().trim();
            if (studentName.isEmpty()) {
                throw new IllegalArgumentException("The student name cannot be left blank.");
            }
            int age = Integer.parseInt(txtAge.getText().trim());
            Student alumno = new Student();
            alumno.setName(studentName);
            alumno.setAge(age);

            String lineaParaLista = "Student: " + alumno.getName() + " | Age: " + alumno.getAge() + " | State: " + alumno.getState();
            listStudents.getItems().add(lineaParaLista);

            txtName.clear();
            txtAge.clear();
            txtName.requestFocus();

        } catch (NumberFormatException e) {
            showErrorAlert("Invalid Input", "Age must be a valid integer number.");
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
