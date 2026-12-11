package brumaAustral.modelo;

public enum CompatibilidadCapsula {

    NESPRESSO("Nespresso", 0),
    DOLCE_GUSTO("Dolce Gusto", 900),
    COMPOSTABLE_PRO("Compostable Pro", 1800);

    private final String etiqueta;
    private final int recargoCapsula;

    CompatibilidadCapsula(String etiqueta, int recargoCapsula) {
        this.etiqueta = etiqueta;
        this.recargoCapsula = recargoCapsula;
    }

    public String getEtiqueta() {
        return etiqueta;
    }

    public int getRecargoCapsula() {
        return recargoCapsula;
    }

    @Override
    public String toString() {
        return etiqueta;
    }
}
