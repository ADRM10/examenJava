package brumaAustral.modelo;

public class CafeMolido extends PedidoCafe {

    private int cantidadBolsas;
    private String tipoMolienda;

    //region GETTERS

    public int getCantidadBolsas() {
        return cantidadBolsas;
    }

    public String getTipoMolienda() {
        return tipoMolienda;
    }
    //endregion

    //region SETTERS

    public void setCantidadBolsas(int nuevaCantidadBolsas) {
        this.cantidadBolsas = nuevaCantidadBolsas;
    }

    public void setTipoMolienda(String nuevoTipoMolienda) {
        this.tipoMolienda = nuevoTipoMolienda;
    }

    //endregion

    //region CONSTRUCTOR

    public CafeMolido(String codigo, String nombreVariedad, Origen origen, int intensidad, Cliente cliente, int nuevaCantidadBolsas, String nuevoTipoMolienda) {
        super(codigo, nombreVariedad, origen, intensidad, cliente);

        this.setCantidadBolsas(nuevaCantidadBolsas);
        this.setTipoMolienda(nuevoTipoMolienda);
    }
    //endregion





}
