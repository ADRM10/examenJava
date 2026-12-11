package brumaAustral.controlador;

import brumaAustral.modelo.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.net.URL;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.ResourceBundle;

public class PedidoControlador implements Initializable {

    @FXML private TextField txtRut, txtNombreCliente, txtTelefono, txtCorreo;
    @FXML private Button btnBuscarCliente;

    // Pedido Base
    @FXML private TextField txtCodigo, txtVariedad;
    @FXML private ComboBox<Origen> cbOrigen;
    @FXML private Slider sliderIntensidad;
    @FXML private Label lblIntensidad;

    // Tipos y paneles dinámicos
    @FXML private ToggleGroup tgTipo;
    @FXML private RadioButton rbGrano, rbMolido, rbCapsulas;
    @FXML private VBox panelGrano, panelMolido, panelCapsulas;

    // Específicos
    @FXML private Spinner<Integer> spinPeso, spinBolsas, spinCajas;
    @FXML private ComboBox<NivelTueste> cbTueste;
    @FXML private ComboBox<TipoMolienda> cbMolienda;
    @FXML private ComboBox<CompatibilidadCapsula> cbCompatibilidad;

    // Tabla y Filtros
    @FXML private TextField txtBuscar;
    @FXML private ComboBox<String> cbFiltroEstado, cbFiltroTipo;
    @FXML private TableView<PedidoCafe> tblPedidos;
    @FXML private TableColumn<PedidoCafe, String> colCodigo, colCliente, colRut, colVariedad, colTipo, colOrigen, colIntensidad, colTotal, colEstado;

    // Resumen
    @FXML private Label lblTotalPedidos, lblMontoTotal;

    private final ObservableList<PedidoCafe> listaPedidos = FXCollections.observableArrayList();
    private FilteredList<PedidoCafe> listaFiltrada;
    private final NumberFormat formatoMoneda = NumberFormat.getCurrencyInstance(new Locale("es", "CL"));

    public void handleBuscarCliente(ActionEvent actionEvent) {
    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {

    }

    public void handleLimpiar(ActionEvent actionEvent) {
    }

    public void handleGuardarPedido(ActionEvent actionEvent) {
    }

    public void handleVerDetalle(ActionEvent actionEvent) {
    }

    public void handleAvanzarEstado(ActionEvent actionEvent) {
    }

    public void handleEliminar(ActionEvent actionEvent) {
    }
}
