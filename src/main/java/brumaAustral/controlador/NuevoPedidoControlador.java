package brumaAustral.controlador;

import brumaAustral.modelo.CompatibilidadCapsula;
import brumaAustral.modelo.NivelTueste;
import brumaAustral.modelo.Origen;
import brumaAustral.modelo.TipoMolienda;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.net.URL;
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

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        
    }

    public void handleBuscarCliente(ActionEvent actionEvent) {
    }

    public void handleLimpiar(ActionEvent actionEvent) {
    }

    public void handleGuardarPedido(ActionEvent actionEvent) {
    }
}
