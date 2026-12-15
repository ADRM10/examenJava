module org.example.brumaaustral {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;

    opens brumaAustral.Aplicacion to javafx.fxml;
    opens brumaAustral.controlador to javafx.fxml;
    opens brumaAustral.modelo to javafx.base;

    exports brumaAustral.Aplicacion;
    exports brumaAustral.controlador;
    exports brumaAustral.modelo;
}