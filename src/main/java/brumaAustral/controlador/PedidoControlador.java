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
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.net.URL;
import java.sql.DriverPropertyInfo;
import java.text.NumberFormat;
import java.util.*;

public class PedidoControlador implements Initializable {

    @FXML
    private TextField txtBuscar;
    @FXML
    private ComboBox<String> cbFiltroEstado, cbFiltroTipo;
    @FXML
    private TableView<PedidoCafe> tblPedidos;
    @FXML
    private TableColumn<PedidoCafe, String> colCodigo, colCliente, colRut, colVariedad, colTipo, colOrigen, colIntensidad,colCaracteristicas , colTotal, colEstado;
    @FXML
    private Label lblTotalPedidos, lblMontoTotal;

    private List<PedidoCafe> todosLosPedidos = new ArrayList<>();
    private List<Cliente> todosLosClientes = new ArrayList<>();
    private ObservableList<PedidoCafe> pedidosMostrados = FXCollections.observableArrayList();
    private NumberFormat formatoMoneda = NumberFormat.getCurrencyInstance(new Locale("es", "CL"));

    private Cliente cliente;
    private ClienteDao clienteDao;
    private PedidoDao pedidoDao;


    @Override
    public void initialize(URL location, ResourceBundle resources) {

        pedidosMostrados = FXCollections.observableArrayList();
        tblPedidos.setItems(pedidosMostrados);

        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colCliente.setCellValueFactory(cellData -> {
            Cliente c = cellData.getValue().getCliente();
            return new SimpleStringProperty(c != null ? c.getNombreCompleto() : "");
        });
        colRut.setCellValueFactory(cellData -> {
            Cliente c = cellData.getValue().getCliente();
            return new SimpleStringProperty(c != null ? c.getRut() : "");
        });
        colVariedad.setCellValueFactory(new PropertyValueFactory<>("variedad"));
        colTipo.setCellValueFactory(cellData ->
            new SimpleStringProperty(obtenerTipoTexto(cellData.getValue()))
        );
        colOrigen.setCellValueFactory(new PropertyValueFactory<>("origen"));
        colIntensidad.setCellValueFactory(new PropertyValueFactory<>("intensidad"));
        colTotal.setCellValueFactory(dato -> new SimpleStringProperty(formatoMoneda.format(dato.getValue().ValorCalculado())));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colCaracteristicas.setCellValueFactory( cellData -> {
            PedidoCafe pedido = cellData.getValue();
            String caracteristicas = "";

            if (pedido instanceof CafeGrano) {
                CafeGrano grano = (CafeGrano) pedido;
                caracteristicas = "Gramos: " + grano.getGramos() + " g " + "\nNivel Tueste: " + grano.getNivelTueste();
            } else if (pedido instanceof CafeMolido) {
                CafeMolido molido = (CafeMolido) pedido;
                caracteristicas = "Bolsas: " + molido.getCantidadBolsas() + " unidades" + "\nTipo Molienda: " + molido.getTipoMolienda();
            } else if (pedido instanceof Capsulas) {
                Capsulas capsulas = (Capsulas) pedido;
                caracteristicas = "Cajas: " + capsulas.getCantidadCajas() + " unidades" + "\nCompatibilidad: " + capsulas.getCompatibilidad();
            }
            return new SimpleStringProperty(caracteristicas);
        });

        cbFiltroEstado.getItems().addAll("Todos", "Recibido", "En preparación", "Listo", "Entregado");
        cbFiltroEstado.setValue("Todos");

        cbFiltroTipo.getItems().addAll("Todos", "Grano", "Molido", "Cápsulas");
        cbFiltroTipo.setValue("Todos");

        try {
            clienteDao = new ClienteDaoMysql();
            todosLosClientes = clienteDao.cargarClientes();

            pedidoDao = new PedidoDaoMysql(todosLosClientes);
            todosLosPedidos = pedidoDao.cargarPedidos();

            actualizarTablaYResumen();

            txtBuscar.textProperty().addListener((obs, viejo, nuevo) -> actualizarTablaYResumen());
            cbFiltroEstado.setOnAction(e -> actualizarTablaYResumen());
            cbFiltroTipo.setOnAction(e -> actualizarTablaYResumen());

        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudieron cargar los datos. " + e.getMessage());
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
                    || p.getVariedad().toLowerCase().contains(texto);

            boolean coincideEstado = "Todos".equals(estadoSeleccionado)
                    || estadoPedido.equalsIgnoreCase(estadoSeleccionado);

            boolean coincideTipo = "Todos".equals(tipoSeleccionado)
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

    public void EditarPedido(ActionEvent actionEvent) {
        PedidoCafe seleccionado = tblPedidos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Atención", "Seleccione un pedido de la tabla para editar.");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/brumaAustral/vista/vista-nuevo-pedido.fxml"));
            Parent root = loader.load();

            NuevoPedidoControlador controladorModal = loader.getController();
            controladorModal.recibirDatos(todosLosPedidos, todosLosClientes, clienteDao, pedidoDao, this);
            controladorModal.cargarPedidoParaEditar(seleccionado);

            Stage ventana = new Stage();
            ventana.setTitle("Bruma Austral - Editar Pedido " + seleccionado.getCodigo());
            ventana.setScene(new Scene(root));
            ventana.initModality(Modality.APPLICATION_MODAL);
            ventana.initOwner(tblPedidos.getScene().getWindow());
            ventana.setResizable(false);
            ventana.showAndWait();

            actualizarTablaYResumen();
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo abrir la ventana de edición: " + e.getMessage());
        }

    }

    public void AvanzarEstado(ActionEvent actionEvent) {
        PedidoCafe seleccionado = tblPedidos.getSelectionModel().getSelectedItem();

        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Atención", "Seleccione un pedido primero.");
            return;
        }
        try {
            EstadoPedido nuevoEstado = seleccionado.getEstado().cambioEstado();

            seleccionado.setEstado(nuevoEstado);

            pedidoDao.actualizarPedido(seleccionado);

            actualizarTablaYResumen();

        } catch (ValidacionExcepcion e) {
            mostrarAlerta(Alert.AlertType.INFORMATION, "Estado final", e.getMessage());
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo actualizar el estado: " + e.getMessage());
        }
    }

    public void Eliminar(ActionEvent actionEvent) {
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
                Cliente dueno = seleccionado.getCliente();

                pedidoDao.borrarPedido(seleccionado);
                dueno.eliminarPedido(seleccionado);
                todosLosPedidos.remove(seleccionado);

                if (dueno.getPedidos().isEmpty()) {
                    clienteDao.borrarCliente(dueno);
                    todosLosClientes.remove(dueno);
                }

                actualizarTablaYResumen();
                mostrarAlerta(Alert.AlertType.INFORMATION, "Eliminado", "El pedido fue eliminado correctamente");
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

    private void actualizarCamposPorTipo (String seleccion){
        boolean esGrano = "Cafe grano".equalsIgnoreCase(seleccion);
        boolean esMolido = "Cafe molido".equalsIgnoreCase(seleccion);
        boolean capsula = "Capsula".equalsIgnoreCase(seleccion);


    }
    private void recargarTablaDesdeBD() throws Exception {
        List<PedidoCafe> pedidosBD = pedidoDao.cargarPedidos();

        for (PedidoCafe pedido : pedidosBD) {
            cliente.agregarPedido(pedido);
        }
        pedidosMostrados.setAll(cliente.getPedidos());
    }

    private void mostrarAlerta(Alert.AlertType alertType, String error, String s) {
        Alert alerta = new Alert(alertType);
        alerta.setTitle(error);
        alerta.setHeaderText(null);
        alerta.setContentText(s);
        alerta.showAndWait();
    }
}




