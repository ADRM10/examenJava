package brumaAustral.modelo;

public class Capsulas extends PedidoCafe implements DetalleTecnico{
    private int cantidadCajas;
    private CompatibilidadCapsula compatibilidad;

    //region GETTERS

    public int getCantidadCajas() {
        return cantidadCajas;
    }

    public CompatibilidadCapsula getCompatibilidad() {
        return compatibilidad;
    }

    //endregion

    //region SETTERS

    public void setCantidadCajas(int nuevaCantidadCajas) {
        if(nuevaCantidadCajas < 1 || nuevaCantidadCajas > 15){
            throw new ValidacionExcepcion("Cantidad inválida. Debe ser un valor entre 1 y 15.");
        }
        this.cantidadCajas = nuevaCantidadCajas;
    }

    public void setCompatibilidad(CompatibilidadCapsula nuevaCompatibilidad) {
        if (nuevaCompatibilidad == null){
            throw new ValidacionExcepcion("Compatibilidad no puede ser nula.");
        }
        this.compatibilidad = nuevaCompatibilidad;
    }

    //endregion

    //region CONSTRUCTOR

    public Capsulas(String codigo, String nombreVariedad, Origen origen, int intensidad, Cliente cliente, int nuevaCantidadCajas, CompatibilidadCapsula nuevaCompatibilidad) {
        super(codigo, nombreVariedad, origen, intensidad, cliente);
        this.setCantidadCajas(nuevaCantidadCajas);
        this.setCompatibilidad(nuevaCompatibilidad);
    }

    public Capsulas(String nuevoCodigo, String nuevoNombreVariedad, Origen nuevoOrigen, int nuevaIntensidad, EstadoPedido nuevoEstado, Cliente nuevoCliente, int nuevaCantidadCajas, CompatibilidadCapsula nuevaCompatibilidad) {
        super(nuevoCodigo, nuevoNombreVariedad, nuevoOrigen, nuevaIntensidad, nuevoEstado, nuevoCliente);
        this.setCantidadCajas(nuevaCantidadCajas);
        this.setCompatibilidad(nuevaCompatibilidad);
    }
    //endregion

    //region METODOS

    @Override
    public double ValorCalculado() {
        return getCantidadCajas() * (6200 + getCompatibilidad().getRecargoCapsula());
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Cajas: " + cantidadCajas
                + " | Compatibilidad: " + compatibilidad.getEtiqueta();
    }

    @Override
    public String Etiquetado() {
        return "***** ETIQUETA *****\n" + toString();
    }

    @Override
    public double MinutosPreparacion() {
        return getCompatibilidad().getMinutosExtra();
    }
    //endregion
}
