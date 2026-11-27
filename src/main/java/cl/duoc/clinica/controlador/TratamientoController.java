package cl.duoc.clinica.controlador;

import cl.duoc.clinica.modelo.Implante;
import cl.duoc.clinica.modelo.Ortodoncia;
import cl.duoc.clinica.modelo.Tratamiento;
import cl.duoc.clinica.repositorio.ImplanteRepository;
import cl.duoc.clinica.repositorio.OrtodonciaRepository;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;

import java.sql.SQLIntegrityConstraintViolationException;

public class TratamientoController {

    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtDescripcion;
    @FXML private TextField txtSesiones;
    @FXML private TextField txtDuracion;
    @FXML private Label lblSeccionEspecifica;
    @FXML private GridPane gridOrtodoncia;
    @FXML private TextField txtTipoBrackets;
    @FXML private CheckBox chkPlanDental;
    @FXML private CheckBox chkFinanciamiento;
    @FXML private CheckBox chkCoronaPorcelana;
    @FXML private TableView<Tratamiento> tablaTratamientos;
    @FXML private TableColumn<Tratamiento, Number> columnaId;
    @FXML private TableColumn<Tratamiento, String> columnaTipo;
    @FXML private TableColumn<Tratamiento, String> columnaDescripcion;
    @FXML private TableColumn<Tratamiento, Number> columnaSesiones;
    @FXML private TableColumn<Tratamiento, Number> columnaDuracion;
    @FXML private TableColumn<Tratamiento, String> columnaDetalle;
    @FXML private TableColumn<Tratamiento, Number> columnaCosto;
    @FXML private TextField txtBuscar;
    @FXML private Label lblMensaje;
    @FXML private Button btnRegistrar;
    @FXML private Button btnCancelarEdicion;
    @FXML private Button btnEditar;

    private final OrtodonciaRepository ortodonciaRepository = new OrtodonciaRepository();
    private final ImplanteRepository implanteRepository = new ImplanteRepository();
    private final ObservableList<Tratamiento> tratamientos = FXCollections.observableArrayList();
    private Tratamiento tratamientoEnEdicion;

    @FXML
    private void initialize() {
        cmbTipo.getItems().addAll("Ortodoncia", "Implante");
        cmbTipo.setValue("Ortodoncia");
        tablaTratamientos.setItems(tratamientos);
        actualizarCampos();
        cargarTratamientos();
        btnCancelarEdicion.setDisable(true);
    }

    private void cargarTratamientos() {
        try {
            tratamientos.clear();
            tratamientos.addAll(ortodonciaRepository.obtenerTodos());
            tratamientos.addAll(implanteRepository.obtenerTodos());
            mostrarMensaje("Tratamientos cargados desde MySQL.", true);
        } catch (Exception ex) {
            mostrarMensaje("No se pudieron cargar los tratamientos: " + ex.getMessage(), false);
        }
    }

    @FXML
    private void cambiarTipo() {
        actualizarCampos();
    }

    private void actualizarCampos() {
        boolean esOrtodoncia = "Ortodoncia".equals(cmbTipo.getValue());
        lblSeccionEspecifica.setText(esOrtodoncia ? "Datos de la ortodoncia" : "Datos del implante");
        gridOrtodoncia.setVisible(esOrtodoncia);
        gridOrtodoncia.setManaged(esOrtodoncia);
        chkCoronaPorcelana.setVisible(!esOrtodoncia);
        chkCoronaPorcelana.setManaged(!esOrtodoncia);
    }

    @FXML
    private void registrar() {
        try {
            String descripcion = txtDescripcion.getText();
            int sesiones = Integer.parseInt(txtSesiones.getText().trim());
            int duracion = Integer.parseInt(txtDuracion.getText().trim());
            String mensajeExito;

            if (tratamientoEnEdicion == null) {
                if ("Ortodoncia".equals(cmbTipo.getValue())) {
                    Ortodoncia ortodoncia = new Ortodoncia(
                            descripcion,
                            sesiones,
                            duracion,
                            txtTipoBrackets.getText(),
                            chkPlanDental.isSelected(),
                            chkFinanciamiento.isSelected());
                    ortodonciaRepository.agregar(ortodoncia);
                } else {
                    Implante implante = new Implante(
                            descripcion,
                            sesiones,
                            duracion,
                            chkCoronaPorcelana.isSelected());
                    implanteRepository.agregar(implante);
                }
                mensajeExito = "Tratamiento registrado correctamente.";
            } else {
                tratamientoEnEdicion.setDescripcion(descripcion);
                tratamientoEnEdicion.setSesiones(sesiones);
                tratamientoEnEdicion.setDuracion(duracion);

                if (tratamientoEnEdicion instanceof Ortodoncia) {
                    Ortodoncia ortodoncia = (Ortodoncia) tratamientoEnEdicion;
                    ortodoncia.setTipoBrackets(txtTipoBrackets.getText());
                    ortodoncia.setPlanDentalPrevio(chkPlanDental.isSelected());
                    ortodoncia.setFinanciamientoActivo(chkFinanciamiento.isSelected());
                    ortodonciaRepository.actualizar(ortodoncia);
                } else {
                    Implante implante = (Implante) tratamientoEnEdicion;
                    implante.setCoronaPorcelana(chkCoronaPorcelana.isSelected());
                    implanteRepository.actualizar(implante);
                }
                mensajeExito = "Tratamiento actualizado correctamente.";
            }

            limpiarFormulario();
            cargarTratamientos();
            mostrarMensaje(mensajeExito, true);

        } catch (NumberFormatException ex) {
            mostrarMensaje("Sesiones y duración deben ser números enteros.", false);
        } catch (IllegalArgumentException ex) {
            mostrarMensaje(ex.getMessage(), false);
        } catch (SQLIntegrityConstraintViolationException ex) {
            mostrarMensaje("Ya existe un tratamiento registrado con esa descripción.", false);
        } catch (Exception ex) {
            mostrarMensaje("No se pudo guardar el tratamiento: " + ex.getMessage(), false);
        }
    }

    @FXML
    private void editarSeleccionado() {
        Tratamiento seleccionado = tablaTratamientos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Seleccione un tratamiento para editar.", false);
            return;
        }

        tratamientoEnEdicion = seleccionado;
        cmbTipo.setValue(seleccionado.getTipo());
        cmbTipo.setDisable(true);
        txtDescripcion.setText(seleccionado.getDescripcion());
        txtSesiones.setText(String.valueOf(seleccionado.getSesiones()));
        txtDuracion.setText(String.valueOf(seleccionado.getDuracion()));

        if (seleccionado instanceof Ortodoncia) {
            Ortodoncia ortodoncia = (Ortodoncia) seleccionado;
            txtTipoBrackets.setText(ortodoncia.getTipoBrackets());
            chkPlanDental.setSelected(ortodoncia.isPlanDentalPrevio());
            chkFinanciamiento.setSelected(ortodoncia.tieneFinanciamientoActivo());
            chkCoronaPorcelana.setSelected(false);
        } else {
            Implante implante = (Implante) seleccionado;
            txtTipoBrackets.clear();
            chkPlanDental.setSelected(false);
            chkFinanciamiento.setSelected(false);
            chkCoronaPorcelana.setSelected(implante.isCoronaPorcelana());
        }

        actualizarCampos();
        btnRegistrar.setText("Guardar cambios");
        btnCancelarEdicion.setDisable(false);
        mostrarMensaje("Editando: " + seleccionado.getDescripcion(), true);
    }

    @FXML
    private void cancelarEdicion() {
        limpiarFormulario();
        cargarTratamientos();
        mostrarMensaje("Edición cancelada.", true);
    }

    @FXML
    private void eliminarSeleccionado() {
        Tratamiento seleccionado = tablaTratamientos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarMensaje("Seleccione un tratamiento para eliminar.", false);
            return;
        }

        try {
            if (seleccionado instanceof Ortodoncia) {
                ortodonciaRepository.eliminar(seleccionado.getId());
            } else {
                implanteRepository.eliminar(seleccionado.getId());
            }
            tratamientos.remove(seleccionado);
            if (tratamientoEnEdicion == seleccionado) {
                limpiarFormulario();
            }
            mostrarMensaje("Tratamiento eliminado correctamente.", true);
        } catch (Exception ex) {
            mostrarMensaje("No se pudo eliminar: " + ex.getMessage(), false);
        }
    }

    @FXML
    private void buscar() {
        String texto = txtBuscar.getText().trim().toLowerCase();
        cargarTratamientos();
        if (!texto.isEmpty()) {
            tratamientos.removeIf(tratamiento -> !tratamiento.getDescripcion().toLowerCase().contains(texto));
        }
        if (tratamientos.isEmpty()) {
            mostrarMensaje("No se encontraron tratamientos.", false);
        }
    }

    @FXML
    private void mostrarTodos() {
        txtBuscar.clear();
        cargarTratamientos();
    }

    private void limpiarFormulario() {
        tratamientoEnEdicion = null;
        cmbTipo.setDisable(false);
        cmbTipo.setValue("Ortodoncia");
        txtDescripcion.clear();
        txtSesiones.clear();
        txtDuracion.clear();
        txtTipoBrackets.clear();
        chkPlanDental.setSelected(false);
        chkFinanciamiento.setSelected(false);
        chkCoronaPorcelana.setSelected(false);
        btnRegistrar.setText("Registrar");
        btnCancelarEdicion.setDisable(true);
        actualizarCampos();
    }

    private void mostrarMensaje(String texto, boolean correcto) {
        lblMensaje.setText(texto);
        lblMensaje.setStyle(correcto
                ? "-fx-padding: 9; -fx-background-color: #edf6ec; -fx-text-fill: #247a3b; -fx-font-weight: bold;"
                : "-fx-padding: 9; -fx-background-color: #fce8e6; -fx-text-fill: #b3261e; -fx-font-weight: bold;");
    }
}
