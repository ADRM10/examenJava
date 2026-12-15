package brumaAustral.dao;

import brumaAustral.modelo.PedidoCafe;

import java.util.List;

public interface PedidoDao {
    public void guardarPedidos(List<PedidoCafe> listaPedidos) throws Exception;

    public List<PedidoCafe> cargarPedidos() throws Exception;

    public void guardarPedido(PedidoCafe pedido) throws Exception;
    public void actualizarPedido(PedidoCafe pedido) throws Exception;
    public void borrarPedido(PedidoCafe pedido) throws Exception;
}
