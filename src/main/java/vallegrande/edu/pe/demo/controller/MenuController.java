package vallegrande.edu.pe.demo.controller;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import vallegrande.edu.pe.demo.view.Vistas;

import java.io.IOException;

public class MenuController {

    @FXML
    private void abrirReparaciones(ActionEvent event) throws IOException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Vistas.mostrar(stage, "reparacion-view.fxml", "TechFix Solutions - Reparaciones");
    }

    @FXML
    private void abrirReporte(ActionEvent event) {
        // Aquí se conectará el reporte con Jasper (siguiente paso)
        Alert alerta = new Alert(Alert.AlertType.INFORMATION, "El reporte se agrega en el siguiente paso.");
        alerta.setHeaderText(null);
        alerta.showAndWait();
    }

    @FXML
    private void salir(ActionEvent event) {
        Platform.exit();
    }
}