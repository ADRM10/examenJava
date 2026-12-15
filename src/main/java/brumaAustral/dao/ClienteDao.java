package brumaAustral.dao;


import brumaAustral.modelo.Cliente;

import java.util.List;

public interface ClienteDao {

    public void guardarClientes(List<Cliente> listaClientes) throws Exception;

    public List<Cliente> cargarClientes() throws Exception;

    public void guardarCliente(Cliente cliente) throws Exception;
    public void actualizarCliente(Cliente cliente) throws Exception;
    public void borrarCliente(Cliente cliente) throws Exception;
}
