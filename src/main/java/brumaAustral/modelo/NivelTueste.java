package brumaAustral.modelo;

public enum NivelTueste {

    CLARO("Claro", 1000, 0),
    MEDIO("Medio", 0, 3),
    OSCURO("Oscuro", 1500, 5);

    private final String etiqueta;
    private final int recargoTueste;
    private final int minutosExtra;

    NivelTueste(String etiqueta, int recargo, int minutos) {
        this.etiqueta = etiqueta;
        this.recargoTueste = recargo;
        this.minutosExtra = minutos;
    }

    public String getEtiqueta(){
        return etiqueta;
    }

    public int getRecargo(){
        return recargoTueste;
    }

    public int getMinutosExtra() {
        return minutosExtra;
    }

    @Override
    public String toString() {
        return etiqueta;
    }

}
