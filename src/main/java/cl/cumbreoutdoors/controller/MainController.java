package cl.cumbreoutdoors.controller;

import cl.cumbreoutdoors.dao.EquipoArriendoDAOImpl;
import cl.cumbreoutdoors.dao.PersistenciaException;
import cl.cumbreoutdoors.model.CarpaExpedicion;
import cl.cumbreoutdoors.model.EquipoArriendo;
import cl.cumbreoutdoors.model.Excursionista;
import cl.cumbreoutdoors.model.MochilaTecnica;
import cl.cumbreoutdoors.repository.ArriendoRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.List;

public class MainController {

    @FXML private TextField txtCodigo, txtMarca, txtDias, txtGarantia, txtEsp1;
    @FXML private ComboBox<String> cbTipo, cbEstado, cbResistencia;
    @FXML private ComboBox<Excursionista> cbExcursionista;
    @FXML private Label lblEsp1, lblMensaje, lblTotal, lblDescuento;
    @FXML private CheckBox chkCubreMochila;

    @FXML private TableView<EquipoArriendo> tblEquipos;
    @FXML private TableColumn<EquipoArriendo, String> colCodigo, colTipo, colMarca, colExcursionista, colDias, colEstado, colValor;

    private final ArriendoRepository repository = new ArriendoRepository(new EquipoArriendoDAOImpl());
    private final ObservableList<EquipoArriendo> listaObservable = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        cbTipo.setItems(FXCollections.observableArrayList("CarpaExpedicion", "MochilaTecnica"));
        cbTipo.getSelectionModel().selectFirst();
        cbTipo.setOnAction(e -> actualizarCamposPorTipo());

        cbEstado.setItems(FXCollections.observableArrayList("Reservado", "En uso", "Devuelto", "Revisado"));
        cbEstado.getSelectionModel().selectFirst();

        cbResistencia.setItems(FXCollections.observableArrayList("3 Estaciones", "4 Estaciones"));
        cbResistencia.getSelectionModel().selectFirst();

        colCodigo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getCodigo()));
        colTipo.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getTipo()));
        colMarca.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getMarca()));
        colExcursionista.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getExcursionista().getNombreCompleto()));
        colDias.setCellValueFactory(d -> new SimpleStringProperty(String.valueOf(d.getValue().getDiasArriendo())));
        colEstado.setCellValueFactory(d -> new SimpleStringProperty(d.getValue().getEstado()));
        colValor.setCellValueFactory(d -> new SimpleStringProperty(String.format("$%,.0f", d.getValue().calcularValorArriendo())));

        tblEquipos.setItems(listaObservable);
        tblEquipos.getSelectionModel().selectedItemProperty().addListener((obs, oldSel, newSel) -> {
            if (newSel != null) cargarEnFormulario(newSel);
        });

        actualizarCamposPorTipo();
        cargarDatos();
    }

    private void actualizarCamposPorTipo() {
        boolean esCarpa = "CarpaExpedicion".equals(cbTipo.getValue());
        lblEsp1.setText(esCarpa ? "Capacidad Personas:" : "Capacidad Litros:");
        cbResistencia.setVisible(esCarpa);
        cbResistencia.setManaged(esCarpa);
        chkCubreMochila.setVisible(!esCarpa);
        chkCubreMochila.setManaged(!esCarpa);
    }

    private void cargarDatos() {
        try {
            cbExcursionista.setItems(FXCollections.observableArrayList(repository.listarExcursionistas()));
            if (!cbExcursionista.getItems().isEmpty()) {
                cbExcursionista.getSelectionModel().selectFirst();
            }
            List<EquipoArriendo> equipos = repository.listarTodos();
            listaObservable.setAll(equipos);
            actualizarTotal();
            lblMensaje.setText("Datos cargados desde MySQL.");
        } catch (PersistenciaException e) {
            lblMensaje.setText("Error BD: " + e.getMessage());
        }
    }

    private void actualizarTotal() {
        double total = repository.calcularTotalConDescuento(listaObservable);
        lblTotal.setText(String.format("Total: $%,.0f", total));
        lblDescuento.setText(listaObservable.size() >= 3 ? "(10% dcto. R4 aplicado)" : "");
    }

    private EquipoArriendo construirDesdeFormulario() {
        String codigo = txtCodigo.getText();
        String marca = txtMarca.getText();
        int dias = Integer.parseInt(txtDias.getText().trim());
        int garantia = Integer.parseInt(txtGarantia.getText().trim());
        String estado = cbEstado.getValue();
        Excursionista exc = cbExcursionista.getValue();
        int esp1 = Integer.parseInt(txtEsp1.getText().trim());

        if ("CarpaExpedicion".equals(cbTipo.getValue())) {
            return new CarpaExpedicion(codigo, marca, dias, garantia, estado, exc, esp1, cbResistencia.getValue());
        } else {
            return new MochilaTecnica(codigo, marca, dias, garantia, estado, exc, esp1, chkCubreMochila.isSelected());
        }
    }

    private void cargarEnFormulario(EquipoArriendo e) {
        txtCodigo.setText(e.getCodigo());
        cbTipo.setValue(e.getTipo());
        txtMarca.setText(e.getMarca());
        txtDias.setText(String.valueOf(e.getDiasArriendo()));
        txtGarantia.setText(String.valueOf(e.getGarantia()));
        cbEstado.setValue(e.getEstado());
        for (Excursionista ex : cbExcursionista.getItems()) {
            if (ex.getRut().equals(e.getExcursionista().getRut())) {
                cbExcursionista.setValue(ex);
                break;
            }
        }
        if (e instanceof CarpaExpedicion carpa) {
            txtEsp1.setText(String.valueOf(carpa.getCapacidadPersonas()));
            cbResistencia.setValue(carpa.getResistenciaClimatica());
        } else if (e instanceof MochilaTecnica mochila) {
            txtEsp1.setText(String.valueOf(mochila.getCapacidadLitros()));
            chkCubreMochila.setSelected(mochila.isIncluyeCubreMochila());
        }
    }

    @FXML
    private void onGuardar() {
        try {
            EquipoArriendo eq = construirDesdeFormulario();
            repository.guardarEquipo(eq);
            cargarDatos();
            lblMensaje.setText("Equipo " + eq.getCodigo() + " registrado.");
        } catch (NumberFormatException ex) {
            lblMensaje.setText("Revisa que días, garantía y capacidad sean números.");
        } catch (IllegalArgumentException | PersistenciaException ex) {
            lblMensaje.setText("Error: " + ex.getMessage());
        }
    }

    @FXML
    private void onActualizar() {
        try {
            EquipoArriendo eq = construirDesdeFormulario();
            repository.actualizarEquipo(eq);
            cargarDatos();
            lblMensaje.setText("Equipo " + eq.getCodigo() + " actualizado.");
        } catch (Exception ex) {
            lblMensaje.setText("Error al actualizar: " + ex.getMessage());
        }
    }

    @FXML
    private void onEliminar() {
        EquipoArriendo sel = tblEquipos.getSelectionModel().getSelectedItem();
        if (sel == null) {
            lblMensaje.setText("Selecciona un equipo de la tabla.");
            return;
        }
        try {
            repository.eliminarEquipo(sel.getCodigo());
            cargarDatos();
            lblMensaje.setText("Equipo " + sel.getCodigo() + " eliminado.");
        } catch (PersistenciaException ex) {
            lblMensaje.setText("Error al eliminar: " + ex.getMessage());
        }
    }

    @FXML
    private void onOrdenarDesc() {
        listaObservable.setAll(repository.ordenarPorValorDescendente(listaObservable));
        lblMensaje.setText("Lista ordenada de mayor a menor valor.");
    }

    @FXML
    private void onLimpiar() {
        txtCodigo.clear();
        txtMarca.clear();
        txtDias.clear();
        txtGarantia.clear();
        txtEsp1.clear();
        chkCubreMochila.setSelected(false);
        tblEquipos.getSelectionModel().clearSelection();
        lblMensaje.setText("Formulario limpio.");
    }
}