package brumaAustral.modelo;

public class ValidacionExcepcion extends IllegalArgumentException{

    public ValidacionExcepcion(String mensaje) {
        super(mensaje);
    }
}
