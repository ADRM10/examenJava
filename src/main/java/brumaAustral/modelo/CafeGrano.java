package brumaAustral.modelo;

public class CafeGrano extends PedidoCafe implements DetalleTecnico{

    private double gramos;
    private NivelTueste nivelTueste;


    // region GETTERS
    public double getGramos() {
        return gramos;
    }

    public NivelTueste getNivelTueste() {
        return nivelTueste;
    }
    //endregion

    //region SETTERS

    public void setGramos(double nuevoGramos) {
        if (nuevoGramos < 250 || nuevoGramos > 5000) {
            throw new ValidacionExcepcion("Cantidad de gramos inválida. Debe ser un valor entre 250 y 5000.");
        }
        this.gramos = nuevoGramos;
    }

    public void setNivelTueste(NivelTueste nuevoNivelTueste) {
        if(nuevoNivelTueste == null){
            throw new ValidacionExcepcion("Nivel de Tueste no puede ser nulo.");
        }
        this.nivelTueste = nuevoNivelTueste;
    }

    //endregion

    //region CONSTRUCTOR

    public CafeGrano(String codigo, String nombreVariedad, Origen origen, int intensidad, Cliente cliente, double nuevoGramos, NivelTueste nuevoNivelTueste) {
        super(codigo, nombreVariedad, origen, intensidad, cliente);
        this.setGramos(nuevoGramos);
        this.setNivelTueste(nuevoNivelTueste);
    }

    public CafeGrano(String nuevoCodigo, String nuevoNombreVariedad, Origen nuevoOrigen, int nuevaIntensidad, EstadoPedido nuevoEstado, Cliente nuevoCliente, double nuevoGramos, NivelTueste nuevoNivelTueste) {
        super(nuevoCodigo, nuevoNombreVariedad, nuevoOrigen, nuevaIntensidad, nuevoEstado, nuevoCliente);
        this.setGramos(nuevoGramos);
        this.setNivelTueste(nuevoNivelTueste);
        }

    //endregion

    //region METODOS

    @Override
    public double ValorCalculado() {
        return  getGramos() * 32 + getNivelTueste().getRecargo();
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Gramos: " + gramos
                + " | Nivel Tueste: " + nivelTueste.getEtiqueta();
    }

    @Override
    public String Etiquetado() {
        return "***** ETIQUETA *****\n" + toString();
    }

    @Override
    public double MinutosPreparacion() {
        double minutos = 10 + (gramos/100)*2;
        return minutos + getNivelTueste().getMinutosExtra();
    }

    //endregion

}


