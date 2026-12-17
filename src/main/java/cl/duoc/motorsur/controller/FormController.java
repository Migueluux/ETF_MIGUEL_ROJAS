package cl.duoc.motorsur.controller;

import cl.duoc.motorsur.model.Auto;
import cl.duoc.motorsur.model.Camion;
import cl.duoc.motorsur.model.Motocicleta;
import cl.duoc.motorsur.model.Propietario;
import cl.duoc.motorsur.model.Vehiculo;
import cl.duoc.motorsur.repository.VehiculoRepository;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.time.Year;

public class FormController {
    @FXML private TextField txtPatente;
    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtMarca;
    @FXML private TextField txtModelo;
    @FXML private TextField txtAnio;
    @FXML private TextField txtKilometraje;
    @FXML private ComboBox<String> cbEstado;

    @FXML private TextField txtRut;
    @FXML private TextField txtNombreProp;
    @FXML private TextField txtTelefono;

    @FXML private TextField txtPuertas;
    @FXML private ComboBox<String> cbCombustible;

    @FXML private TextField txtCilindrada;
    @FXML private ComboBox<String> cbTipoUso;

    @FXML private TextField txtCapacidadCarga;
    @FXML private TextField txtEjes;

    private VehiculoRepository repository;
    private Vehiculo enEdicion;
    private boolean guardado = false;

    @FXML
    public void initialize() {
        cbTipo.getItems().addAll("AUTO", "MOTOCICLETA", "CAMION");
        cbEstado.getItems().addAll("Recibido", "En reparación", "Listo", "Entregado");
        cbCombustible.getItems().addAll("bencina", "diésel", "eléctrico");
        cbTipoUso.getItems().addAll("urbana", "deportiva", "todoterreno");

        cbTipo.setValue("AUTO");
        cbEstado.setValue("Recibido");
        cbCombustible.setValue("bencina");
        cbTipoUso.setValue("urbana");

        cbTipo.valueProperty().addListener((obs, oldV, newV) -> actualizarCamposPorTipo(newV));
        actualizarCamposPorTipo("AUTO");
    }

    public void configurar(VehiculoRepository repository, Vehiculo vehiculo) {
        this.repository = repository;
        this.enEdicion = vehiculo;
        if (vehiculo != null) {
            txtPatente.setText(vehiculo.getPatente());
            txtPatente.setDisable(true);
            cbTipo.setValue(vehiculo.getTipo());
            cbTipo.setDisable(true);
            txtMarca.setText(vehiculo.getMarca());
            txtModelo.setText(vehiculo.getModelo());
            txtAnio.setText(String.valueOf(vehiculo.getAnioFabricacion()));
            txtKilometraje.setText(String.valueOf(vehiculo.getKilometraje()));
            cbEstado.setValue(vehiculo.getEstado());

            txtRut.setText(vehiculo.getPropietario().getRut());
            txtNombreProp.setText(vehiculo.getPropietario().getNombreCompleto());
            txtTelefono.setText(vehiculo.getPropietario().getTelefono());

            if (vehiculo instanceof Auto a) {
                txtPuertas.setText(String.valueOf(a.getCantidadPuertas()));
                cbCombustible.setValue(a.getCombustible());
            } else if (vehiculo instanceof Motocicleta m) {
                txtCilindrada.setText(String.valueOf(m.getCilindrada()));
                cbTipoUso.setValue(m.getTipoUso());
            } else if (vehiculo instanceof Camion c) {
                txtCapacidadCarga.setText(String.valueOf(c.getCapacidadCarga()));
                txtEjes.setText(String.valueOf(c.getCantidadEjes()));
            }
            actualizarCamposPorTipo(vehiculo.getTipo());
        }
    }

    private void actualizarCamposPorTipo(String tipo) {
        boolean esAuto = "AUTO".equalsIgnoreCase(tipo);
        boolean esMoto = "MOTOCICLETA".equalsIgnoreCase(tipo);
        boolean esCamion = "CAMION".equalsIgnoreCase(tipo);

        txtPuertas.setDisable(!esAuto);
        cbCombustible.setDisable(!esAuto);

        txtCilindrada.setDisable(!esMoto);
        cbTipoUso.setDisable(!esMoto);

        txtCapacidadCarga.setDisable(!esCamion);
        txtEjes.setDisable(!esCamion);
    }

    @FXML
    private void onGuardar() {
        try {
            String tipo = cbTipo.getValue();
            String patente = txtPatente.getText().trim().toUpperCase();

            if ("MOTOCICLETA".equals(tipo)) {
                if (!patente.matches("^[A-Z]{3}\\d{2}$")) {
                    throw new IllegalArgumentException("Patente de motocicleta inválida (formato: BCD12).");
                }
            } else {
                if (!patente.matches("^([A-Z]{4}\\d{2}|[A-Z]{2}\\d{4})$")) {
                    throw new IllegalArgumentException("Patente inválida (formato: BCDF12 o AB1234).");
                }
            }

            String marca = txtMarca.getText().trim();
            String modelo = txtModelo.getText().trim();
            if (marca.isEmpty() || modelo.isEmpty()) {
                throw new IllegalArgumentException("La marca y el modelo son obligatorios.");
            }

            int anioActual = Year.now().getValue();
            int anio = Integer.parseInt(txtAnio.getText().trim());
            if (anio < 1980 || anio > anioActual) {
                throw new IllegalArgumentException("El año debe estar entre 1980 y " + anioActual + ".");
            }

            int kilometraje = Integer.parseInt(txtKilometraje.getText().trim());
            if (kilometraje < 0) {
                throw new IllegalArgumentException("El kilometraje no puede ser negativo.");
            }

            String rut = txtRut.getText().trim();
            String nombre = txtNombreProp.getText().trim();
            String telefono = txtTelefono.getText().trim();
            if (rut.isEmpty() || nombre.isEmpty() || !telefono.matches("^\\d{9}$")) {
                throw new IllegalArgumentException("Revisa los datos del propietario (teléfono de 9 dígitos).");
            }

            Propietario prop = new Propietario(rut, nombre, telefono);
            String estado = cbEstado.getValue();
            Vehiculo vehiculo;

            if ("AUTO".equals(tipo)) {
                int puertas = Integer.parseInt(txtPuertas.getText().trim());
                if (puertas < 2 || puertas > 5) {
                    throw new IllegalArgumentException("La cantidad de puertas debe estar entre 2 y 5.");
                }
                vehiculo = new Auto(patente, prop, marca, modelo, anio, kilometraje, estado, puertas, cbCombustible.getValue());
            } else if ("MOTOCICLETA".equals(tipo)) {
                int cilindrada = Integer.parseInt(txtCilindrada.getText().trim());
                if (cilindrada < 50 || cilindrada > 2000) {
                    throw new IllegalArgumentException("La cilindrada debe estar entre 50 y 2000 cc.");
                }
                vehiculo = new Motocicleta(patente, prop, marca, modelo, anio, kilometraje, estado, cilindrada, cbTipoUso.getValue());
            } else {
                double carga = Double.parseDouble(txtCapacidadCarga.getText().trim().replace(",", "."));
                if (carga <= 0 || carga > 45) {
                    throw new IllegalArgumentException("La capacidad de carga debe ser mayor a 0 y hasta 45 toneladas.");
                }
                int ejes = Integer.parseInt(txtEjes.getText().trim());
                if (ejes < 2 || ejes > 9) {
                    throw new IllegalArgumentException("La cantidad de ejes debe estar entre 2 y 9.");
                }
                vehiculo = new Camion(patente, prop, marca, modelo, anio, kilometraje, estado, carga, ejes);
            }

            if (enEdicion == null) {
                repository.registrar(vehiculo);
            } else {
                repository.actualizar(vehiculo);
            }
            guardado = true;
            cerrar();
        } catch (NumberFormatException e) {
            mostrarError("Los campos numéricos deben contener números válidos.");
        } catch (Exception e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onCancelar() {
        cerrar();
    }

    private void cerrar() {
        ((Stage) txtPatente.getScene().getWindow()).close();
    }

    public boolean isGuardado() {
        return guardado;
    }

    private void mostrarError(String msg) {
        Alert a = new Alert(Alert.AlertType.ERROR, msg, ButtonType.OK);
        a.setHeaderText(null);
        a.showAndWait();
    }
}
