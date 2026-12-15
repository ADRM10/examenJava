package brumaAustral.controlador;

import brumaAustral.dao.ClienteDao;
import brumaAustral.dao.ClienteDaoMysql;
import brumaAustral.dao.PedidoDao;
import brumaAustral.dao.PedidoDaoMysql;
import brumaAustral.modelo.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class NuevoPedidoControlador implements Initializable {

    @FXML private TextField txtRut, txtNombreCliente, txtTelefono, txtCorreo;
    @FXML private TextField txtCodigo, txtVariedad;
    @FXML private ComboBox<Origen> cbOrigen;
    @FXML private Slider sliderIntensidad;
    @FXML private Label lblIntensidad;

    @FXML private ToggleGroup tgTipo;
    @FXML private RadioButton rbGrano, rbMolido, rbCapsulas;
    @FXML private VBox panelGrano, panelMolido, panelCapsulas;

    @FXML private Spinner<Integer> spinPeso, spinBolsas, spinCajas;
    @FXML private ComboBox<NivelTueste> cbTueste;
    @FXML private ComboBox<TipoMolienda> cbMolienda;
    @FXML private ComboBox<CompatibilidadCapsula> cbCompatibilidad;

    private List<PedidoCafe> todosLosPedidos;
    private List<Cliente> todosLosClientes;
    private PedidoControlador controladorPrincipal;
    private ClienteDao clienteDao;
    private PedidoDao pedidoDao;

    @FXML
    public void initialize(URL location, ResourceBundle resources) {


        txtCodigo.setEditable(false);

        sliderIntensidad.valueProperty().addListener((obs, viejo, nuevo) -> {
            lblIntensidad.setText(String.valueOf(nuevo.intValue()));
        });

        tgTipo.selectedToggleProperty().addListener((obs, viejo, nuevo) -> {
            panelGrano.setVisible(rbGrano.isSelected());
            panelMolido.setVisible(rbMolido.isSelected());
            panelCapsulas.setVisible(rbCapsulas.isSelected());
        });

        txtRut.focusedProperty().addListener((obs, teniaFoco, tieneFoco) -> {
            if (!tieneFoco && txtRut.getText() != null && !txtRut.getText().trim().isEmpty()) {
                Cliente encontrado = buscarClientePorRut(txtRut.getText().trim());
                if (encontrado != null) {
                    txtNombreCliente.setText(encontrado.getNombreCompleto());
                    txtTelefono.setText(encontrado.getTelefono());
                    txtCorreo.setText(encontrado.getCorreo());
                }
            }
        });

        cbOrigen.getItems().addAll(Origen.values());
        cbTueste.getItems().addAll(NivelTueste.values());
        cbMolienda.getItems().addAll(TipoMolienda.values());
        cbCompatibilidad.getItems().addAll(CompatibilidadCapsula.values());

        spinPeso.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(250, 5000, 250, 250));
        spinBolsas.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 20, 1));
        spinCajas.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(1, 15, 1));
        
    }

    private Cliente buscarClientePorRut(String rutBuscado) {
        if (todosLosClientes == null) {
            return null;
        }
        for (Cliente c : todosLosClientes) {
            if (c.getRut().equalsIgnoreCase(rutBuscado)) {
                return c;
            }
        }
        return null;
    }

    public void limpiarFormulario(ActionEvent actionEvent) {
        txtRut.clear();
        txtNombreCliente.clear();
        txtTelefono.clear();
        txtCorreo.clear();
        txtCodigo.setText(generarSiguienteCodigo());
        txtVariedad.clear();
        cbOrigen.setValue(null);
        sliderIntensidad.setValue(5);
        rbGrano.setSelected(true);
        cbTueste.setValue(null);
        cbMolienda.setValue(null);
        cbCompatibilidad.setValue(null);
        spinPeso.getValueFactory().setValue(250);
        spinBolsas.getValueFactory().setValue(1);
        spinCajas.getValueFactory().setValue(1);
    }

    public void guardarPedido(ActionEvent actionEvent) {

        try {
            String codigoIngresado = txtCodigo.getText() == null ? "" : txtCodigo.getText().trim().toUpperCase();
            for (PedidoCafe p : todosLosPedidos) {
                if (p.getCodigo().equalsIgnoreCase(codigoIngresado)) {
                    mostrarAlerta(Alert.AlertType.ERROR, "Código Repetido", "Ya existe un pedido con el código " + codigoIngresado);
                    return;
                }
            }

            String rutIngresado = txtRut.getText() == null ? "" : txtRut.getText().trim();
            Cliente cliente = buscarClientePorRut(rutIngresado);

            if (cliente == null) {
                cliente = new Cliente(rutIngresado, txtNombreCliente.getText(), txtTelefono.getText(), txtCorreo.getText());

                clienteDao.guardarCliente(cliente);

                todosLosClientes.add(cliente);
            } else {
                cliente.setNombreCompleto(txtNombreCliente.getText());
                cliente.setTelefono(txtTelefono.getText());
                cliente.setCorreo(txtCorreo.getText());

                clienteDao.actualizarCliente(cliente);
            }

            String variedad = txtVariedad.getText();
            Origen origen = cbOrigen.getValue();
            int intensidad = (int) sliderIntensidad.getValue();
            PedidoCafe nuevoPedido;

            if (rbGrano.isSelected()) {
                double gramos = spinPeso.getValue().doubleValue();
                nuevoPedido = new CafeGrano(codigoIngresado, variedad, origen, intensidad, cliente, gramos, cbTueste.getValue());
            } else if (rbMolido.isSelected()) {
                int bolsas = spinBolsas.getValue();
                nuevoPedido = new CafeMolido(codigoIngresado, variedad, origen, intensidad, cliente, bolsas, cbMolienda.getValue());
            } else {
                int cajas = spinCajas.getValue();
                nuevoPedido = new Capsulas(codigoIngresado, variedad, origen, intensidad, cliente, cajas, cbCompatibilidad.getValue());
            }

            pedidoDao.guardarPedido(nuevoPedido);

            cliente.agregarPedido((nuevoPedido));
            todosLosPedidos.add(nuevoPedido);

            if (controladorPrincipal != null) {
                controladorPrincipal.actualizarTablaYResumen();
            }

            mostrarAlerta(Alert.AlertType.INFORMATION, "Pedido Guardado", "El pedido " + nuevoPedido.getCodigo() + " fue registrado con éxito.");

            Stage ventanaActual = (Stage) txtCodigo.getScene().getWindow();
            ventanaActual.close();

        } catch (ValidacionExcepcion e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Validación", e.getMessage());
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "Ocurrió un problema al guardar.");
        }

    }

    public void recibirDatos(List<PedidoCafe> pedidos, List<Cliente> clientes, ClienteDao clienteDao, PedidoDao pedidoDao, PedidoControlador principal) {
        this.todosLosPedidos = pedidos;
        this.todosLosClientes = clientes;
        this.clienteDao = clienteDao;
        this.pedidoDao = pedidoDao;
        this.controladorPrincipal = principal;

        txtCodigo.setText(generarSiguienteCodigo());
    }

    private String generarSiguienteCodigo() {
        int mayor = 0;

        if (todosLosPedidos != null) {
            for (PedidoCafe p : todosLosPedidos) {
                String codigoActual = p.getCodigo();
                if (codigoActual != null && codigoActual.startsWith("CAF-") && codigoActual.length() == 8) {
                    String parteNumerica = codigoActual.substring(4);
                    int numero = Integer.parseInt(parteNumerica);
                    if (numero > mayor) {
                        mayor = numero;
                    }
                }
            }
        }

        int siguiente = mayor + 1;
        return String.format("CAF-%04d", siguiente);
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
