package brumaAustral.modelo;

import brumaAustral.util.validador;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Cliente {

    private String rut;
    private String nombreCompleto;
    private String telefono;
    private String correo;
    private List<PedidoCafe> pedidos = new ArrayList<>();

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

    public List<PedidoCafe> getPedidos() {
        return pedidos;
    }

    // endregion

    // region SETTERS

    public void setRut(String nuevoRut) {
        if (nuevoRut == null || nuevoRut.trim().isEmpty()){
            throw new ValidacionExcepcion("El Rut no puede estar vacío.");
        }
        this.rut = nuevoRut;
    }

    public void setNombreCompleto(String nuevoNombreCompleto) {
        if(nuevoNombreCompleto == null || nuevoNombreCompleto.trim().isEmpty()){
            throw new ValidacionExcepcion("El nombre no puede estar vacío.");
        }
        this.nombreCompleto = nuevoNombreCompleto;
    }

    public void setTelefono(String nuevoTelefono) {
        if(nuevoTelefono == null || nuevoTelefono.trim().isEmpty()){
            throw new ValidacionExcepcion("El número de teléfono no puede estar vacío");
        }
        //Acepta exactamente 9 dígitos
        if (!nuevoTelefono.matches("\\d{9}")) {
            throw new ValidacionExcepcion("El número debe tener 9 dígitos.");
        }
        this.telefono = nuevoTelefono;
    }

    public void setCorreo(String nuevoCorreo) {
        if(nuevoCorreo == null || nuevoCorreo.trim().isEmpty()){
            throw new ValidacionExcepcion("El correo no puede estar vacío.");
        }
        this.correo = nuevoCorreo;
    }

    public void setPedidos(List<PedidoCafe> pedidos) {
        this.pedidos = pedidos;
    }
    // endregion

    // region CONSTRUCTOR

    public Cliente(String nuevoRut, String nuevoNombreCompleto, String nuevoTelefono, String nuevoCorreo) {
        this.setRut(nuevoRut);
        this.setNombreCompleto(nuevoNombreCompleto);
        this.setTelefono(nuevoTelefono);
        this.setCorreo(nuevoCorreo);
        this.pedidos = new ArrayList<>();
    }

    // endregion

    // region COLECCIÓN

    public void agregarPedido(PedidoCafe pedido) {
        if(pedido == null){
            throw new ValidacionExcepcion("El pedido no puede ser nulo.");
        }
        pedidos.add(pedido);
    }

    public void eliminarPedido(PedidoCafe pedido) {
        if (pedido == null) {
            throw new ValidacionExcepcion("El pedido no puede ser nulo.");
        }
        pedidos.remove(pedido);
        }

    public int getCantidadPedidos() {
        return pedidos.size();
    }

    // endregion

    @Override
    public String toString() {
        return nombreCompleto + " (" + rut + ")";
    }
}
