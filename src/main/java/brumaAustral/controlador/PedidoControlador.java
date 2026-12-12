package brumaAustral.controlador;

import brumaAustral.modelo.*;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.net.URL;
import java.text.NumberFormat;
import java.util.*;

public class PedidoControlador implements Initializable {

    @FXML private TextField txtBuscar;
    @FXML private ComboBox<String> cbFiltroEstado, cbFiltroTipo;
    @FXML private TableView<PedidoCafe> tblPedidos;
    @FXML private TableColumn<PedidoCafe, String> colCodigo, colCliente, colRut, colVariedad, colTipo, colOrigen, colIntensidad, colTotal, colEstado;
    @FXML private Label lblTotalPedidos, lblMontoTotal;

    private List<PedidoCafe> todosLosPedidos = new ArrayList<>();
    private List<Cliente> todosLosClientes = new ArrayList<>();
    private ObservableList<PedidoCafe> pedidosMostrados = FXCollections.observableArrayList();
    private NumberFormat formatoMoneda = NumberFormat.getCurrencyInstance(new Locale("es", "CL"));

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        cbFiltroEstado.getItems().addAll("Todos", "RECIBIDO", "EN_PREPARACION", "LISTO", "ENTREGADO");
        cbFiltroEstado.setValue("Todos");

        cbFiltroTipo.getItems().addAll("Todos", "Grano", "Molido", "Cápsulas");
        cbFiltroTipo.setValue("Todos");

        colCodigo.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getCodigo()));
        colCliente.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getCliente().getNombreCompleto()));
        colRut.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getCliente().getRut()));
        colVariedad.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getNombreVariedad()));
        colOrigen.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getOrigen().name()));
        colIntensidad.setCellValueFactory(dato -> new SimpleStringProperty(String.valueOf(dato.getValue().getIntensidad())));
        colTotal.setCellValueFactory(dato -> new SimpleStringProperty(formatoMoneda.format(dato.getValue().ValorCalculado())));
        colEstado.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getEstado().name()));

        tblPedidos.setItems(pedidosMostrados);

        txtBuscar.textProperty().addListener((obs, viejo, nuevo) -> actualizarTablaYResumen());
        cbFiltroEstado.setOnAction(e -> actualizarTablaYResumen());
        cbFiltroTipo.setOnAction(e -> actualizarTablaYResumen());

        actualizarTablaYResumen();
    }

    public void actualizarTablaYResumen() {

    }

    public void handleVerDetalle(ActionEvent actionEvent) {
    }

    public void handleAvanzarEstado(ActionEvent actionEvent) {
    }

    public void handleEliminar(ActionEvent actionEvent) {
    }

    public void handleAbrirNuevoPedido(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/brumaAustral/vista/vista-nuevo-pedido.fxml"));
            Parent root = loader.load();

            NuevoPedidoControlador controladorModal = loader.getController();
            controladorModal.recibirDatos(todosLosPedidos, todosLosClientes, this);

            Stage ventana = new Stage();
            ventana.setTitle("Bruma Austral - Registrar Nuevo Pedido");
            ventana.setScene(new Scene(root));
            ventana.initModality(Modality.APPLICATION_MODAL);
            ventana.initOwner(tblPedidos.getScene().getWindow());
            ventana.setResizable(false);
            ventana.showAndWait();
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo abrir la ventana: " + e.getMessage());
        }
    }

    private void mostrarAlerta(Alert.AlertType alertType, String error, String s) {
    }
}


