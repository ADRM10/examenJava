package brumaAustral.modelo;

public class CafeMolido extends PedidoCafe implements DetalleTecnico{

    private int cantidadBolsas;
    private TipoMolienda tipoMolienda;

    //region GETTERS

    public int getCantidadBolsas() {
        return cantidadBolsas;
    }

    public TipoMolienda getTipoMolienda() {
        return tipoMolienda;
    }
    //endregion

    //region SETTERS

    public void setCantidadBolsas(int nuevaCantidadBolsas) {
    if (nuevaCantidadBolsas < 1 || nuevaCantidadBolsas > 20){
        throw new ValidacionExcepcion("Cantidad inválida. Debe ser un valor entre 1 y 20.");
    }
        this.cantidadBolsas = nuevaCantidadBolsas;
    }

    public void setTipoMolienda(TipoMolienda nuevoTipoMolienda) {
        if (nuevoTipoMolienda == null){
            throw new ValidacionExcepcion("El tipo de molienda no puede ser nulo.");
        }
        this.tipoMolienda = nuevoTipoMolienda;
    }

    //endregion

    //region CONSTRUCTOR

    public CafeMolido(String codigo, String nombreVariedad, Origen origen, int intensidad, Cliente cliente, int nuevaCantidadBolsas, TipoMolienda nuevoTipoMolienda) {
        super(codigo, nombreVariedad, origen, intensidad, cliente);
        this.setCantidadBolsas(nuevaCantidadBolsas);
        this.setTipoMolienda(nuevoTipoMolienda);
    }

    public CafeMolido(String nuevoCodigo, String nuevoNombreVariedad, Origen nuevoOrigen, int nuevaIntensidad, EstadoPedido nuevoEstado, Cliente nuevoCliente, int nuevaCantidadBolsas, TipoMolienda nuevoTipoMolienda) {
        super(nuevoCodigo, nuevoNombreVariedad, nuevoOrigen, nuevaIntensidad, nuevoEstado, nuevoCliente);
        this.setCantidadBolsas(nuevaCantidadBolsas);
        this.setTipoMolienda(nuevoTipoMolienda);
    }

    //endregion

    //region METODOS

    @Override
    public double ValorCalculado() {
        return getCantidadBolsas() * (8500 + getTipoMolienda().getRecargo());
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Bolsas: " + cantidadBolsas
                + " | Tipo Molienda: " + tipoMolienda.getEtiqueta();
    }

    @Override
    public String Etiquetado() {
        return "***** ETIQUETA *****\n" + toString();
    }

    @Override
    public double MinutosPreparacion() {
        return cantidadBolsas * (getTipoMolienda().getMinutosExtra() * 5);
    }
    //endregion



}
