package brumaAustral.Aplicacion;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class brumaAustralAplicacion extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(brumaAustralAplicacion.class.getResource("/brumaAustral/vista/vista-pedidos.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("Cafeteria Bruma Austral");
        stage.setScene(scene);
        stage.show();
    }
}

