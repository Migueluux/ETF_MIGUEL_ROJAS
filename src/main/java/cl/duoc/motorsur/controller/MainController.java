package cl.duoc.motorsur.controller;

import cl.duoc.motorsur.MainApp;
import cl.duoc.motorsur.dao.VehiculoDAOImpl;
import cl.duoc.motorsur.model.Vehiculo;
import cl.duoc.motorsur.repository.VehiculoRepository;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Optional;

public class MainController {
    @FXML private TextField txtBuscar;
    @FXML private TableView<Vehiculo> tablaVehiculos;
    @FXML private TableColumn<Vehiculo, String> colPatente;
    @FXML private TableColumn<Vehiculo, String> colTipo;
    @FXML private TableColumn<Vehiculo, String> colPropietario;
    @FXML private TableColumn<Vehiculo, String> colMarcaModelo;
    @FXML private TableColumn<Vehiculo, String> colEstado;
    @FXML private TableColumn<Vehiculo, Number> colCosto;
    @FXML private Label lblMensaje;

    private final VehiculoRepository repository = new VehiculoRepository(new VehiculoDAOImpl());
    private final ObservableList<Vehiculo> datos = FXCollections.observableArrayList();
    private FilteredList<Vehiculo> datosFiltrados;

    @FXML
    public void initialize() {
        colPatente.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPatente()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));
        colPropietario.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getPropietario().toString()));
        colMarcaModelo.setCellValueFactory(c -> new SimpleStringProperty(
                c.getValue().getMarca() + " " + c.getValue().getModelo()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));
        colCosto.setCellValueFactory(c -> new SimpleIntegerProperty(c.getValue().calcularCostoMantencion()));

        datosFiltrados = new FilteredList<>(datos, v -> true);
        tablaVehiculos.setItems(datosFiltrados);

        txtBuscar.textProperty().addListener((obs, oldVal, newVal) -> aplicarFiltro(newVal));
        cargarDatos();
    }

    private void aplicarFiltro(String texto) {
        String filtro = texto == null ? "" : texto.trim().toLowerCase();
        datosFiltrados.setPredicate(v -> {
            if (filtro.isEmpty()) return true;
            return v.getPatente().toLowerCase().contains(filtro)
                    || v.getPropietario().getRut().toLowerCase().contains(filtro)
                    || v.getPropietario().getNombreCompleto().toLowerCase().contains(filtro);
        });
    }

    private void cargarDatos() {
        try {
            datos.setAll(repository.listarTodos());
            lblMensaje.setText("Total vehículos registrados: " + datos.size());
        } catch (SQLException e) {
            mostrarError("No fue posible conectarse a la base de datos: " + e.getMessage());
        }
    }

    @FXML
    private void onNuevo() {
        abrirFormulario(null);
    }

    @FXML
    private void onEditar() {
        Vehiculo seleccionado = tablaVehiculos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarInfo("Selecciona un vehículo para editar.");
            return;
        }
        abrirFormulario(seleccionado);
    }

    @FXML
    private void onEliminar() {
        Vehiculo seleccionado = tablaVehiculos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarInfo("Selecciona un vehículo para eliminar.");
            return;
        }
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Confirmar eliminación");
        confirm.setHeaderText(null);
        confirm.setContentText("¿Eliminar el vehículo con patente " + seleccionado.getPatente() + "?");
        Optional<ButtonType> res = confirm.showAndWait();
        if (res.isPresent() && res.get() == ButtonType.OK) {
            try {
                repository.eliminar(seleccionado.getPatente());
                cargarDatos();
            } catch (SQLException e) {
                mostrarError("Error al eliminar: " + e.getMessage());
            }
        }
    }

    private void abrirFormulario(Vehiculo vehiculo) {
        try {
            FXMLLoader loader = new FXMLLoader(MainApp.class.getResource("form-view.fxml"));
            Scene scene = new Scene(loader.load(), 500, 650);
            scene.getStylesheets().add(MainApp.class.getResource("styles.css").toExternalForm());

            FormController formController = loader.getController();
            formController.configurar(repository, vehiculo);

            Stage stage = new Stage();
            stage.setTitle(vehiculo == null ? "Registrar Vehículo" : "Editar Vehículo");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(scene);
            stage.showAndWait();

            if (formController.isGuardado()) {
                cargarDatos();
            }
        } catch (IOException e) {
            mostrarError("Error al abrir el formulario: " + e.getMessage());
        }
    }

    private void mostrarError(String msg) {
        lblMensaje.setText(msg);
        Alert a = new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK);
        a.setHeaderText(null);
        a.showAndWait();
    }

    private void mostrarInfo(String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION, msg, ButtonType.OK);
        a.setHeaderText(null);
        a.showAndWait();
    }
}
