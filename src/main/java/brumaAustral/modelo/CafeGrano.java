package brumaAustral.modelo;

public class CafeGrano extends PedidoCafe {

    private double gramos;
    private String nivelTueste;


    // region GETTERS
    public double getGramos() {
        return gramos;
    }

    public String getNivelTueste() {
        return nivelTueste;
    }
    //endregion

    //region SETTERS

    public void setGramos(double nuevoGramos) {
        this.gramos = nuevoGramos;
    }

    public void setNivelTueste(String nuevoNivelTueste) {
        this.nivelTueste = nuevoNivelTueste;
    }

    //endregion

    //region CONSTRUCTOR

    public CafeGrano(String codigo, String nombreVariedad, Origen origen, int intensidad, Cliente cliente, double nuevoGramos, String nuevoNivelTueste) {
        super(codigo, nombreVariedad, origen, intensidad, cliente);

        this.setGramos(nuevoGramos);
        this.setNivelTueste(nuevoNivelTueste);
    }
    //endregion

}


