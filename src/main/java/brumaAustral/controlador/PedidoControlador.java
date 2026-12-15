package brumaAustral.controlador;

import brumaAustral.dao.ClienteDao;
import brumaAustral.dao.ClienteDaoMysql;
import brumaAustral.dao.PedidoDao;
import brumaAustral.dao.PedidoDaoMysql;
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

    private ClienteDao clienteDao;
    private PedidoDao pedidoDao;

    @Override
    public void initialize(URL location, ResourceBundle resources) {

        cbFiltroEstado.getItems().addAll("Todos", "Recibido", "En preparación", "Listo", "Entregado");
        cbFiltroEstado.setValue("Todos");

        cbFiltroTipo.getItems().addAll("Todos", "Grano", "Molido", "Cápsulas");
        cbFiltroTipo.setValue("Todos");

        colCodigo.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getCodigo()));
        colCliente.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getCliente().getNombreCompleto()));
        colRut.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getCliente().getRut()));
        colVariedad.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getNombreVariedad()));
        colTipo.setCellValueFactory(dato -> new SimpleStringProperty(obtenerTipoTexto(dato.getValue())));
        colOrigen.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getOrigen().name()));
        colIntensidad.setCellValueFactory(dato -> new SimpleStringProperty(String.valueOf(dato.getValue().getIntensidad())));
        colTotal.setCellValueFactory(dato -> new SimpleStringProperty(formatoMoneda.format(dato.getValue().ValorCalculado())));
        colEstado.setCellValueFactory(dato -> new SimpleStringProperty(dato.getValue().getEstado().name()));

        tblPedidos.setItems(pedidosMostrados);

        txtBuscar.textProperty().addListener((obs, viejo, nuevo) -> actualizarTablaYResumen());
        cbFiltroEstado.setOnAction(e -> actualizarTablaYResumen());
        cbFiltroTipo.setOnAction(e -> actualizarTablaYResumen());

        cargarDatosBd();
        actualizarTablaYResumen();
    }

    private void cargarDatosBd() {
        try {
            clienteDao = new ClienteDaoMysql();
            todosLosClientes = clienteDao.cargarClientes();

            pedidoDao = new PedidoDaoMysql(todosLosClientes);
            todosLosPedidos = pedidoDao.cargarPedidos();
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Base de Datos", "No se pudieron cargar los datos: " + e.getMessage());
        }
    }

    private String obtenerTipoTexto(PedidoCafe p) {
        if (p instanceof CafeGrano) {
            return "Grano";
        } else if (p instanceof CafeMolido) {
            return "Molido";
        } else {
            return "Cápsulas";
        }
    }

    public void actualizarTablaYResumen() {
        pedidosMostrados.clear();

        String texto = "";
        if (txtBuscar.getText() != null) {
            texto = txtBuscar.getText().toLowerCase().trim();
        }
        String estadoSeleccionado = cbFiltroEstado.getValue();
        String tipoSeleccionado = cbFiltroTipo.getValue();

        double sumaTotal = 0;

        for (PedidoCafe p : todosLosPedidos) {
            String tipoPedido = obtenerTipoTexto(p);
            String estadoPedido = p.getEstado().getEtiqueta();

            boolean coincideTexto = texto.isEmpty()
                    || p.getCodigo().toLowerCase().contains(texto)
                    || p.getCliente().getRut().toLowerCase().contains(texto)
                    || p.getCliente().getNombreCompleto().toLowerCase().contains(texto)
                    || p.getNombreVariedad().toLowerCase().contains(texto);

            boolean coincideEstado = estadoSeleccionado.equals("Todos")
                    || estadoPedido.equalsIgnoreCase(estadoSeleccionado);

            boolean coincideTipo = tipoSeleccionado.equals("Todos")
                    || tipoPedido.equalsIgnoreCase(tipoSeleccionado);

            if (coincideTexto && coincideEstado && coincideTipo) {
                pedidosMostrados.add(p);
                sumaTotal = sumaTotal + p.ValorCalculado();
            }
        }

        tblPedidos.refresh();
        lblTotalPedidos.setText("Total Pedidos: " + pedidosMostrados.size());
        lblMontoTotal.setText("Monto Total: " + formatoMoneda.format(sumaTotal));

    }

    public void handleVerDetalle(ActionEvent actionEvent) {

    }

    public void handleAvanzarEstado(ActionEvent actionEvent) {

    }

    public void handleEliminar(ActionEvent actionEvent) {
        PedidoCafe seleccionado = tblPedidos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Atención", "Seleccione un pedido para eliminar.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar");
        confirmacion.setHeaderText("¿Desea eliminar el pedido: " + seleccionado.getCodigo() + "?");
        confirmacion.setContentText("Cliente: " + seleccionado.getCliente().getNombreCompleto());

        Optional<ButtonType> respuesta = confirmacion.showAndWait();
        if (respuesta.isPresent() && respuesta.get() == ButtonType.OK) {
            try {
                if (pedidoDao != null) {
                    pedidoDao.borrarPedido(seleccionado);
                }
                seleccionado.getCliente().eliminarPedido(seleccionado);
                todosLosPedidos.remove(seleccionado);
                actualizarTablaYResumen();
            } catch (Exception e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error de Base de Datos", "No se pudo eliminar el pedido: " + e.getMessage());
            }
        }
    }

    public void handleAbrirNuevoPedido(ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/brumaAustral/vista/vista-nuevo-pedido.fxml"));
            Parent root = loader.load();

            NuevoPedidoControlador controladorModal = loader.getController();
            controladorModal.recibirDatos(todosLosPedidos, todosLosClientes, clienteDao, pedidoDao, this);

            Stage ventana = new Stage();
            ventana.setTitle("Bruma Austral - Registrar Nuevo Pedido");
            ventana.setScene(new Scene(root));
            ventana.initModality(Modality.APPLICATION_MODAL);
            ventana.initOwner(tblPedidos.getScene().getWindow());
            ventana.setResizable(false);
            ventana.showAndWait();

            actualizarTablaYResumen();
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo abrir la ventana: " + e.getMessage());
        }
    }

    private void mostrarAlerta(Alert.AlertType alertType, String error, String s) {
        Alert alerta = new Alert(alertType);
        alerta.setTitle(error);
        alerta.setHeaderText(null);
        alerta.setContentText(s);
        alerta.showAndWait();
    }
}


