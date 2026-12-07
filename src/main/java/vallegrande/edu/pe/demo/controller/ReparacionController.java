package vallegrande.edu.pe.demo.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.Toggle;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;
import vallegrande.edu.pe.demo.model.Opcion;
import vallegrande.edu.pe.demo.model.Reparacion;
import vallegrande.edu.pe.demo.model.ReparacionDAO;
import vallegrande.edu.pe.demo.view.Vistas;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Optional;

public class ReparacionController {

    // Formulario
    @FXML private TextField txtDni;
    @FXML private TextField txtNombre;
    @FXML private ComboBox<Opcion> cmbTipo;
    @FXML private ComboBox<Opcion> cmbTecnico;
    @FXML private TextField txtMarca;
    @FXML private TextField txtModelo;
    @FXML private DatePicker dpFecha;
    @FXML private TextField txtCosto;
    @FXML private ToggleGroup grupoEstado;
    @FXML private CheckBox chkGarantia;
    @FXML private TextField txtProblema;
    @FXML private TextField txtDiagnostico;

    // Tabla
    @FXML private TableView<Reparacion> tabla;
    @FXML private TableColumn<Reparacion, Integer> colCodigo;
    @FXML private TableColumn<Reparacion, String> colDni;
    @FXML private TableColumn<Reparacion, String> colNombre;
    @FXML private TableColumn<Reparacion, String> colTipo;
    @FXML private TableColumn<Reparacion, String> colMarca;
    @FXML private TableColumn<Reparacion, String> colModelo;
    @FXML private TableColumn<Reparacion, LocalDate> colFecha;
    @FXML private TableColumn<Reparacion, String> colTecnico;
    @FXML private TableColumn<Reparacion, String> colEstado;
    @FXML private TableColumn<Reparacion, Double> colCosto;
    @FXML private TableColumn<Reparacion, String> colGarantia;

    private final ReparacionDAO dao = new ReparacionDAO();

    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colDni.setCellValueFactory(new PropertyValueFactory<>("dni"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colTipo.setCellValueFactory(new PropertyValueFactory<>("tipo"));
        colMarca.setCellValueFactory(new PropertyValueFactory<>("marca"));
        colModelo.setCellValueFactory(new PropertyValueFactory<>("modelo"));
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));
        colTecnico.setCellValueFactory(new PropertyValueFactory<>("tecnico"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colCosto.setCellValueFactory(new PropertyValueFactory<>("costo"));
        colGarantia.setCellValueFactory(new PropertyValueFactory<>("garantiaTexto"));

        // Al seleccionar una fila, se carga en el formulario (para actualizar)
        tabla.getSelectionModel().selectedItemProperty().addListener((obs, anterior, nuevo) -> {
            if (nuevo != null) {
                cargarFormulario(nuevo);
            }
        });

        try {
            cmbTipo.setItems(FXCollections.observableArrayList(dao.listarTipos()));
            cmbTecnico.setItems(FXCollections.observableArrayList(dao.listarTecnicos()));
        } catch (SQLException e) {
            mostrarError(e);
        }

        limpiar();
        cargarTabla();
    }

    // ---------- Acciones de los botones ----------

    @FXML
    private void guardar() {
        Reparacion r = leerFormulario();
        if (r == null) {
            return;
        }
        try {
            dao.insertar(r);
            alerta(Alert.AlertType.INFORMATION, "Reparacion registrada correctamente.");
            limpiar();
            cargarTabla();
        } catch (SQLException e) {
            mostrarError(e);
        }
    }

    @FXML
    private void actualizar() {
        Reparacion seleccionada = tabla.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            alerta(Alert.AlertType.WARNING, "Seleccione una reparacion de la tabla.");
            return;
        }
        Reparacion r = leerFormulario();
        if (r == null) {
            return;
        }
        r.setCodigo(seleccionada.getCodigo());
        try {
            dao.actualizar(r);
            alerta(Alert.AlertType.INFORMATION, "Reparacion actualizada correctamente.");
            limpiar();
            cargarTabla();
        } catch (SQLException e) {
            mostrarError(e);
        }
    }

    @FXML
    private void eliminar() {
        Reparacion seleccionada = tabla.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            alerta(Alert.AlertType.WARNING, "Seleccione una reparacion de la tabla.");
            return;
        }
        Alert confirmar = new Alert(Alert.AlertType.CONFIRMATION,
                "Desea eliminar la reparacion " + seleccionada.getCodigo() + "?");
        confirmar.setHeaderText(null);
        Optional<ButtonType> respuesta = confirmar.showAndWait();
        if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {
            try {
                dao.eliminarLogico(seleccionada.getCodigo());
                limpiar();
                cargarTabla();
            } catch (SQLException e) {
                mostrarError(e);
            }
        }
    }

    @FXML
    private void limpiar() {
        txtDni.clear();
        txtNombre.clear();
        cmbTipo.setValue(null);
        cmbTecnico.setValue(null);
        txtMarca.clear();
        txtModelo.clear();
        dpFecha.setValue(LocalDate.now());
        txtCosto.clear();
        seleccionarEstado("Pendiente");
        chkGarantia.setSelected(false);
        txtProblema.clear();
        txtDiagnostico.clear();
        tabla.getSelectionModel().clearSelection();
    }

    @FXML
    private void volver(ActionEvent event) throws IOException {
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Vistas.mostrar(stage, "menu-view.fxml", "TechFix Solutions - Menu principal");
    }

    // ---------- Apoyo ----------

    private void cargarTabla() {
        try {
            tabla.setItems(FXCollections.observableArrayList(dao.listar()));
        } catch (SQLException e) {
            mostrarError(e);
        }
    }

    private void cargarFormulario(Reparacion r) {
        txtDni.setText(r.getDni());
        txtNombre.setText(r.getNombre());
        for (Opcion o : cmbTipo.getItems()) {
            if (o.id() == r.getIdTipo()) {
                cmbTipo.setValue(o);
            }
        }
        for (Opcion o : cmbTecnico.getItems()) {
            if (o.id() == r.getIdTecnico()) {
                cmbTecnico.setValue(o);
            }
        }
        txtMarca.setText(r.getMarca());
        txtModelo.setText(r.getModelo());
        dpFecha.setValue(r.getFecha());
        txtCosto.setText(String.valueOf(r.getCosto()));
        seleccionarEstado(r.getEstado());
        chkGarantia.setSelected(r.isGarantia());
        txtProblema.setText(r.getProblema());
        txtDiagnostico.setText(r.getDiagnostico() == null ? "" : r.getDiagnostico());
    }

    private void seleccionarEstado(String estado) {
        for (Toggle t : grupoEstado.getToggles()) {
            if (((RadioButton) t).getText().equals(estado)) {
                t.setSelected(true);
            }
        }
    }

    /** Valida el formulario. Devuelve null (y avisa) si hay algun dato incorrecto. */
    private Reparacion leerFormulario() {
        String dni = txtDni.getText().trim();
        if (!dni.matches("\\d{8}")) {
            alerta(Alert.AlertType.WARNING, "El DNI debe tener exactamente 8 digitos.");
            return null;
        }
        if (txtNombre.getText().isBlank() || txtMarca.getText().isBlank()
                || txtModelo.getText().isBlank() || txtProblema.getText().isBlank()) {
            alerta(Alert.AlertType.WARNING,
                    "Complete nombre, marca, modelo y problema reportado.");
            return null;
        }
        if (cmbTipo.getValue() == null || cmbTecnico.getValue() == null || dpFecha.getValue() == null) {
            alerta(Alert.AlertType.WARNING, "Seleccione tipo de dispositivo, tecnico y fecha.");
            return null;
        }

        double costo = 0;
        String textoCosto = txtCosto.getText().trim();
        if (!textoCosto.isEmpty()) {
            try {
                costo = Double.parseDouble(textoCosto);
            } catch (NumberFormatException e) {
                alerta(Alert.AlertType.WARNING, "El costo debe ser un numero (ejemplo: 120.50).");
                return null;
            }
            if (costo < 0) {
                alerta(Alert.AlertType.WARNING, "El costo no puede ser negativo.");
                return null;
            }
        }

        Reparacion r = new Reparacion();
        r.setDni(dni);
        r.setNombre(txtNombre.getText().trim());
        r.setIdTipo(cmbTipo.getValue().id());
        r.setMarca(txtMarca.getText().trim());
        r.setModelo(txtModelo.getText().trim());
        r.setFecha(dpFecha.getValue());
        r.setIdTecnico(cmbTecnico.getValue().id());
        r.setProblema(txtProblema.getText().trim());
        r.setDiagnostico(txtDiagnostico.getText().trim());
        r.setEstado(((RadioButton) grupoEstado.getSelectedToggle()).getText());
        r.setCosto(costo);
        r.setGarantia(chkGarantia.isSelected());
        return r;
    }

    private void alerta(Alert.AlertType tipo, String mensaje) {
        Alert a = new Alert(tipo, mensaje);
        a.setHeaderText(null);
        a.showAndWait();
    }

    private void mostrarError(SQLException e) {
        String mensaje;
        if (e.getErrorCode() == 1062) {
            mensaje = "El DNI ya esta registrado.";
        } else if (e.getErrorCode() == 3819) {
            mensaje = "Los datos no cumplen las restricciones de la base (DNI de 8 digitos).";
        } else {
            mensaje = "Error de base de datos: " + e.getMessage();
        }
        alerta(Alert.AlertType.ERROR, mensaje);
    }
}