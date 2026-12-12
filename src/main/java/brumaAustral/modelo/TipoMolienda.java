package brumaAustral.modelo;

public enum TipoMolienda {

    ESPRESSO("Espresso", 1200,1),
    FILTRADO("Filtrado", 0, 3),
    PRENSA("Prensa", 0,4),
    MOKA("Moka", 600,1);

    private final String etiqueta;
    private final int recargoMolienda;
    private final int minutosExtra;

    TipoMolienda(String etiqueta, int recargo, int minutos) {
        this.etiqueta = etiqueta;
        this.recargoMolienda = recargo;
        this.minutosExtra = minutos;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public int getRecargo() {
        return recargoMolienda;
    }

    public int getMinutosExtra() {
        return minutosExtra;
    }

    @Override
    public String toString() {
        return etiqueta;
    }

}
