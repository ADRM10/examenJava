package brumaAustral.modelo;

public enum EstadoPedido {

    RECIBIDO("RECIBIDO"),
    EN_PREPARACION("En preparación"),
    LISTO("Listo"),
    ENTREGADO("Entregado");

    private final String etiqueta;

    EstadoPedido(String etiqueta) {
        this.etiqueta = etiqueta;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public EstadoPedido siguiente() {
        return switch (this) {
            case RECIBIDO -> EN_PREPARACION;
            case EN_PREPARACION -> LISTO;
            case LISTO -> ENTREGADO;
            case ENTREGADO -> null;
        };
    }

    public boolean esUltimo() {
        return this == ENTREGADO;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
