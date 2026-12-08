package brumaAustral.modelo;

public class validacionExcepcion extends IllegalArgumentException{

    public validacionExcepcion(String mensaje) {
        super(mensaje);
    }
}
