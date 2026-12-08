package brumaAustral.modelo;

import brumaAustral.util.validador;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class cliente {

    private final String rut;
    private String nombreCompleto;
    private String telefono;
    private String correo;
    private final List<pedidoCafe> pedidos;

    // region CONSTRUCTOR

    public cliente(String rut, String nombreCompleto, String telefono, String correo) {
        this.rut = validador.validarRut(rut);
        setNombreCompleto(nombreCompleto);
        setTelefono(telefono);
        setCorreo(correo);
        this.pedidos = new ArrayList<>();
    }

    // endregion

    // region GETTERS

    public String getRut() {
        return rut;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getCorreo() {
        return correo;
    }

    // endregion

    // region SETTERS

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = validador.validarTextoObligatorio(nombreCompleto, "Nombre completo", 3, 100);
    }

    public void setTelefono(String telefono) {
        this.telefono = validador.validarTelefono(telefono);
    }

    public void setCorreo(String correo) {
        this.correo = validador.validarCorreo(correo);
    }

    // endregion

    // region COLECCIÓN

    public void agregarPedido(pedidoCafe pedido) {
        validador.validarNoNulo(pedido, "pedido");
        if (!this.pedidos.contains(pedido)){
            this.pedidos.add(pedido);
        }
    }

    public void eliminarPedido(pedidoCafe pedido) {
        if (pedido != null) {
            this.pedidos.remove(pedido);
        }
    }

    public int getCantidadPedidos() {
        return this.pedidos.size();
    }

    public List<pedidoCafe> getPedidos() {
        return Collections.unmodifiableList(this.pedidos);
    }
    // endregion


    @Override
    public String toString() {
        return nombreCompleto + " (" + rut + ")";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        cliente otro = (cliente) o;
        return Objects.equals(rut, otro.rut);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rut);
    }
}
