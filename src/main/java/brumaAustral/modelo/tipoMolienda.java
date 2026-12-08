package brumaAustral.modelo;

public enum tipoMolienda {

    ESPRESSO("Espresso", 1200),
    FILTRADO("Filtrado", 0),
    PRENSA("Prensa", 0),
    MOKA("Moka", 600);

    private final String etiqueta;
    private final int recargoMolienda;

    tipoMolienda(String etiqueta, int recargo) {
        this.etiqueta = etiqueta;
        this.recargoMolienda = recargo;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public int getRecargo() {
        return recargoMolienda;
    }

    @Override
    public String toString() {
        return etiqueta;
    }

}
