package brumaAustral.modelo;

public enum EstadoPedido {

    RECIBIDO("Recibido"),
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

    public EstadoPedido cambioEstado() {
        if (this == RECIBIDO) {
            return EN_PREPARACION;
        }
        if (this == EN_PREPARACION) {
            return LISTO;
        }
        if (this == LISTO) {
            return ENTREGADO;
        }
        throw new ValidacionExcepcion("El pedido ya fue entregado.");
    }

    public boolean esUltimo() {
        return this == ENTREGADO;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
