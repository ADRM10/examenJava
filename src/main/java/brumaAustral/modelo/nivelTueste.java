package brumaAustral.modelo;

public enum nivelTueste {

    CLARO("Claro", 1000),
    MEDIO("Medio", 0),
    OSCURO("Oscuro", 1500);

    private final String etiqueta;
    private final int recargoTueste;

    nivelTueste(String etiqueta, int recargo) {
        this.etiqueta = etiqueta;
        this.recargoTueste = recargo;
    }

    public String getEtiqueta(){
        return etiqueta;
    }

    public int getRecargo(){
        return recargoTueste;
    }

    @Override
    public String toString() {
        return etiqueta;
    }

}
