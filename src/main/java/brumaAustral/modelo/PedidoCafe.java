package brumaAustral.modelo;

public abstract class PedidoCafe {

    // region ATRIBUTOS

    private String codigo;
    private String variedad;
    private Origen origen;
    private int intensidad;
    private EstadoPedido estado;
    private Cliente cliente;

    // endregion

    // region GETTERS

    public String getCodigo() {
        return codigo;
    }

    public String getVariedad() {
        return variedad;
    }

    public Origen getOrigen() {
        return origen;
    }

    public int getIntensidad() {
        return intensidad;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    // endregion

    // region SETTERS

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new ValidacionExcepcion("El código no puede estar vacío.");
        }
        String nuevoCodigo = codigo.trim().toUpperCase();
        if (!nuevoCodigo.matches("CAF-\\d{4}")){
            throw new ValidacionExcepcion("El código debe tener el formato CAF- seguido de 4 dígitos numéricos (CAF-0000).");
        }
        this.codigo = nuevoCodigo;
    }

    public void setVariedad(String nuevaVariedad) {
        if(nuevaVariedad == null || nuevaVariedad.trim().isEmpty()) {
            throw new ValidacionExcepcion("El nombre no puede estar vacío.");
        }
        this.variedad = nuevaVariedad;
    }

    public void setOrigen(Origen nuevoOrigen) {
        if(nuevoOrigen == null){
            throw new ValidacionExcepcion("Debe seleccionar una opción.");
        }
        this.origen = nuevoOrigen;
    }

    public void setIntensidad(int nuevaIntensidad) {
        if (nuevaIntensidad < 1 || nuevaIntensidad > 10){
            throw new ValidacionExcepcion("La intensidad debe tener un valor de 1 a 10.");
        }
        this.intensidad = nuevaIntensidad;
    }

    public void setEstado(EstadoPedido nuevoEstado) {
        if(nuevoEstado == null){
            throw new ValidacionExcepcion("Debe seleccionar un estado.");
        }
        this.estado = nuevoEstado;
    }

    public void setCliente(Cliente nuevoCliente) {
        if(nuevoCliente == null){
            throw new ValidacionExcepcion("Debe seleccionar un cliente.");
        }
        this.cliente = nuevoCliente;
    }

    // endregion

    // region CONSTRUCTORES

    // constructor corto
    public PedidoCafe(String codigo, String variedad, Origen origen, int intensidad, Cliente cliente) {
        this(codigo, variedad, origen, intensidad, EstadoPedido.RECIBIDO, cliente);
    }
    //constructor completo, pedidos existentes
    public PedidoCafe(String nuevoCodigo, String nuevaVariedad, Origen nuevoOrigen, int nuevaIntensidad, EstadoPedido nuevoEstado, Cliente nuevoCliente) {
        this.setCodigo(nuevoCodigo);
        this.setVariedad(nuevaVariedad);
        this.setOrigen(nuevoOrigen);
        this.setIntensidad(nuevaIntensidad);
        this.setEstado(nuevoEstado);
        this.setCliente(nuevoCliente);
    }
    // endregion


    // region METODOS


    @Override
    public String toString() {
        return "Código de pedido: " + codigo
                + " | Variedad: " + variedad
                + " | Origen: " + origen.getNombre()
                + " | Intensidad: " + intensidad;
    }

    public abstract double ValorCalculado();

    // endregion

    // ola vania
    // ola damian (oﾟvﾟ)ノ
}

