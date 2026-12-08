package brumaAustral.modelo;

public abstract class   pedidoCafe {

    // region ATRIBUTOS

    private String nombreVariedad;
    private Origen origen;
    private int intensidad;

    // endregion

    // region CONSTRUCTOR

    public pedidoCafe(String nombreVariedad, Origen origen, int intensidad) {
        setNombreVariedad(nombreVariedad);
        setOrigen(origen);
        setIntensidad(intensidad);
    }

    // endregion

    // region GETTERS

    public String getNombreVariedad() {
        return nombreVariedad;
    }

    public Origen getOrigen() {
        return origen;
    }

    public int getIntensidad() {
        return intensidad;
    }

    // endregion

    // region SETTERS

    public void setNombreVariedad(String nombreVariedad) {
        if (nombreVariedad == null || nombreVariedad.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la variedad no puede estar vacío.");
        }
        String nombre = nombreVariedad.trim();
        if (nombre.length() < 3 || nombre.length() > 60) {
            throw new IllegalArgumentException("El nombre de la variedad debe tener entre 3 y 60 caracteres.");
        }
        this.nombreVariedad = nombre;
    }

    public void setOrigen(Origen origen) {
        if (origen == null) {
            throw new IllegalArgumentException("Debe seleccionar un origen.");
        }
        this.origen = origen;
    }

    public void setIntensidad(int intensidad) {
        if (intensidad < 1 || intensidad > 10) {
            throw new IllegalArgumentException("La intensidad debe tener un valor de 1 a 10.");
        }
        this.intensidad = intensidad;
    }

    // endregion
}

