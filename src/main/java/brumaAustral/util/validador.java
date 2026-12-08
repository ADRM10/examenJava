package brumaAustral.util;

import brumaAustral.modelo.validacionExcepcion;

import java.util.regex.Pattern;

public final class validador {

    private static final Pattern PATRON_CODIGO = Pattern.compile("^CAF-\\d{4}$");
    private static final Pattern PATRON_TELEFONO = Pattern.compile("^\\d{9}$");
    private static final Pattern PATRON_CORREO = Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");

    private validador() { }

    public static String validarTextoObligatorio(String valor, String nombreCampo, int min, int max) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new validacionExcepcion("El campo " + nombreCampo + " es obligatorio y no puede permanecer vacío.");
        }
        String limpio = valor.trim();
        if (limpio.length() < min || limpio.length() > max) {
            throw new validacionExcepcion("El campo " + nombreCampo + " debe tener entre " + min + " y " + max + " caracteres.");
        }
        return limpio;
    }

    public static int validarRangoEntero (int valor, String nombreCampo, int min, int max) {
        if (valor < min || valor > max) {
            throw new validacionExcepcion("El campo " + nombreCampo + " debe estar entre " + min + " y " + max + ".");
        }
        return valor;
    }

    public static <T> T validarNoNulo(T objeto, String nombreCampo) {
        if (objeto == null) {
            throw new validacionExcepcion("Debe seleccionar una opción válida para '" + nombreCampo + "'.");
        }
        return objeto;
    }

    public static String validarCodigoPedido(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new validacionExcepcion("El código de pedido es obligatorio.");
        }
        String limpio = codigo.trim().toUpperCase();
        if (!PATRON_CODIGO.matcher(limpio).matches()) {
            throw new validacionExcepcion(
                    "El código de pedido debe tener el formato CAF-0000 (prefijo CAF- seguido de 4 dígitos, ej: CAF-1001)."
            );
        }
        return limpio;
    }

    public static String validarTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            throw new validacionExcepcion("El teléfono del cliente es obligatorio.");
        }
        String limpio = telefono.trim();
        if (!PATRON_TELEFONO.matcher(limpio).matches()) {
            throw new validacionExcepcion("El teléfono debe contener exactamente 9 dígitos numéricos (ej: 912345678).");
        }
        return limpio;
    }

    public static String validarCorreo(String correo) {
        if (correo == null || correo.trim().isEmpty()) {
            throw new validacionExcepcion("El correo electrónico del cliente es obligatorio.");
        }
        String limpio = correo.trim();
        if (!PATRON_CORREO.matcher(limpio).matches()) {
            throw new validacionExcepcion("El correo electrónico ingresado no tiene un formato válido (ej: cliente@dominio.cl).");
        }
        return limpio;
    }

    public static String validarRut(String rut) {
        if (rut == null || rut.trim().isEmpty()) {
            throw new validacionExcepcion("El RUT del cliente es obligatorio.");
        }
        String limpio = rut.trim().replace(".", "").replace("-", "").toUpperCase();
        if (limpio.length() < 8 || limpio.length() > 9) {
            throw new validacionExcepcion("El RUT ingresado no tiene una longitud válida (ej: 12345678-9).");
        }

        String cuerpoStr = limpio.substring(0, limpio.length() - 1);
        char dvIngresado = limpio.charAt(limpio.length() - 1);

        int cuerpo;
        try {
            cuerpo = Integer.parseInt(cuerpoStr);
        } catch (NumberFormatException e) {
            throw new validacionExcepcion("El cuerpo del RUT debe contener solo números.");
        }

        char dvCalculado = calcularDv(cuerpo);
        if (dvIngresado != dvCalculado) {
            throw new validacionExcepcion("El dígito verificador del RUT es incorrecto.");
        }

        return cuerpo + "-" + dvCalculado; // Retorna formato normalizado sin puntos: 12345678-9
    }

    private static char calcularDv(int rut) {
        int m = 0, s = 1;
        for (; rut != 0; rut /= 10) {
            s = (s + rut % 10 * (9 - m++ % 6)) % 11;
        }
        return (char) (s != 0 ? s + 47 : 75);
    }
}

