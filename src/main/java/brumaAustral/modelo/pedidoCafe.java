package brumaAustral.modelo;

import brumaAustral.util.validador;

public abstract class   pedidoCafe {

    // region ATRIBUTOS

    private final String codigo;
    private String nombreVariedad;
    private Origen origen;
    private int intensidad;
    private estadoPedido estado;
    private cliente cliente;

    // endregion

    // region CONSTRUCTORES

    public pedidoCafe(String codigo, String nombreVariedad, Origen origen, int intensidad, cliente cliente) {
        this(codigo, nombreVariedad, origen, intensidad, estadoPedido.RECIBIDO, cliente);
    }

    public pedidoCafe(String codigo, String nombreVariedad, Origen origen, int intensidad, estadoPedido estado, cliente cliente) {
        this.codigo = validador.validarCodigoPedido(codigo);
        setNombreVariedad(nombreVariedad);
        setOrigen(origen);
        setIntensidad(intensidad);
        setEstado(estado);
        setCliente(cliente);
    }
    // endregion

    // region GETTERS

    public String getCodigo() {
        return codigo;
    }

    public String getNombreVariedad() {
        return nombreVariedad;
    }

    public Origen getOrigen() {
        return origen;
    }

    public int getIntensidad() {
        return intensidad;
    }

    public estadoPedido getEstado() {
        return estado;
    }

    public cliente getCliente() {
        return cliente;
    }

    // endregion

    // region SETTERS

    public void setNombreVariedad(String nombreVariedad) {
        this.nombreVariedad = validador.validarTextoObligatorio(nombreVariedad, "Nombre completo", 3, 60);
    }

    public void setOrigen(Origen origen) {
        this.origen = validador.validarNoNulo(origen, "origen");
    }

    public void setIntensidad(int intensidad) {
        this.intensidad = validador.validarRangoEntero(intensidad, "intensidad", 1, 10);
    }

    public void setEstado(estadoPedido estado) {
        this.estado = validador.validarNoNulo(estado, "Estado del pedido");
    }

    public void setCliente(cliente cliente) {
        this.cliente = validador.validarNoNulo(cliente, "Cliente");
    }

    // endregion

    // region METODOS ABSTRACTOS
    // endregion

    // ola vania
}

