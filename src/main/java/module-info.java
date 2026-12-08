module org.example.brumaaustral {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.brumaaustral to javafx.fxml;
    exports org.example.brumaaustral;
}