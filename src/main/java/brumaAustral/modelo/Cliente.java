package brumaAustral.modelo;

import java.util.ArrayList;
import java.util.List;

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

    public void setRut(String rut) {
        if (rut == null || rut.trim().isEmpty()){
            throw new ValidacionExcepcion("El Rut no puede estar vacío.");
        }
        String nuevoRut = rut.trim().toUpperCase();
        if (!nuevoRut.matches("\\d{7,8}-[\\dK]")) {
            throw new ValidacionExcepcion("El rut debe tener el formato 12345678-9 sin puntos y con guión.");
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
        if (!nuevoCorreo.contains("@") || !nuevoCorreo.contains(".")){
            throw new ValidacionExcepcion("El correo debe contener @ y . Ej. nombre@correo.cl");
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
