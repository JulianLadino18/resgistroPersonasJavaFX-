package com.example.taller2tabladatos;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.cell.PropertyValueFactory;

public class HelloController {

    @FXML
    private Button btnGuardar;

    @FXML
    private Button btnVerDatos;

    @FXML
    private TableColumn<Datos, String> colNombre;

    @FXML
    private TableColumn<Datos, String> colSexo;

    @FXML
    private TableColumn<Datos, String> colCiudad;

    @FXML
    private TableView<Datos> tabDatos;

    @FXML
    private TextField txtCiudad;

    @FXML
    private TextField txtNombre;

    @FXML
    private TextField txtSexo;

    private ObservableList<Datos> datos = FXCollections.observableArrayList();

    public void initialize(){
        //TODO
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colNombre.setStyle("-fx-allignment: CENTER-LEFT");
        colSexo.setCellValueFactory(new PropertyValueFactory<>("sexo"));
        colSexo.setStyle("-fx-allignment: CENTER-LEFT");
        colCiudad.setCellValueFactory(new PropertyValueFactory<>("ciudad"));
        colCiudad.setStyle("-fx-allignment: CENTER-LEFT");

    }

    @FXML
    private void btnGuardar(ActionEvent event){
        if(!"".equals(txtNombre.getText().trim())){
            datos.add(new Datos(txtNombre.getText().trim(),txtSexo.getText().trim(),txtCiudad.getText().trim()));
            tabDatos.setItems(datos);
            tabDatos.refresh();
            txtNombre.setText("");
            txtSexo.setText("");
            txtCiudad.setText("");
        }else {
            Alert alerta = new Alert(Alert.AlertType.INFORMATION);
            alerta.setHeaderText("Mensaje de informacion");
            alerta.setTitle("Dialogo de advertencia");
            alerta.setContentText("Es necesario que se escriba un nombre");
            alerta.showAndWait();
        }
    }
    @FXML
    private void setBtnVerDatos(ActionEvent event) {
        StringBuilder mensaje = new StringBuilder();
        for (Datos persona : datos) {
            mensaje.append(persona.getNombre()).append(" ").append(persona.getSexo()).append(" ").append(persona.getCiudad()).append("\n");
        }
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setTitle("Personas");
        alerta.setHeaderText("Datos:");
        alerta.setContentText(mensaje.toString());
        alerta.showAndWait();
    }
}
