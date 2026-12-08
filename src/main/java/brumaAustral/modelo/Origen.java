package brumaAustral.modelo;

public enum Origen {

    COLOMBIA("Colombia"),
    BRASIL("Brasil"),
    ETIOPIA("Etiopía"),
    PERU("Perú"),
    GUATEMALA("Guatemala");

    private final String nombre;

    Origen(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public static Origen desdeTexto(String texto) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("Debe seleccionar un origen.");
        }
        for (Origen o : values()) {
            if (o.nombre.equalsIgnoreCase(texto.trim())) {
                return o;
            }
        }
        throw new IllegalArgumentException(
                "El origen debe ser Colombia, Brasil, Etiopía, Perú o Guatemala.");
    }

    @Override
    public String toString() {
        return nombre;
    }
}

