package brumaAustral.modelo;

public enum CompatibilidadCapsula {

    NESPRESSO("Nespresso", 0, 5),
    DOLCE_GUSTO("Dolce Gusto", 900, 8),
    COMPOSTABLE_PRO("Compostable Pro", 1800, 10);

    private final String etiqueta;
    private final int recargoCapsula;
    private final int minutosExtra;

    CompatibilidadCapsula(String etiqueta, int recargoCapsula, int minutos) {
        this.etiqueta = etiqueta;
        this.recargoCapsula = recargoCapsula;
        this.minutosExtra = minutos;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public int getRecargoCapsula() {
        return recargoCapsula;
    }

    public int getMinutosExtra() {
        return minutosExtra;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
