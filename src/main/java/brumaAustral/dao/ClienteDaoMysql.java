package brumaAustral.dao;

import brumaAustral.config.Conexion;
import brumaAustral.modelo.Cliente;
import com.mysql.cj.xdevapi.Client;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ClienteDaoMysql implements ClienteDao{


    @Override
    public void guardarClientes(List<Cliente> listaClientes) throws Exception {
        try (Connection c = Conexion.conectar()){
            String sql = "INSERT INTO cliente"
                    + "(rut, nombre_completo, telefono, correo)"
                    + "VALUES (?,?,?,?)";
            PreparedStatement stmt = c.prepareStatement(sql);

            for (Cliente cliente : listaClientes) {
                stmt.setString(1,cliente.getRut());
                stmt.setString(2,cliente.getNombreCompleto());
                stmt.setString(3,cliente.getTelefono());
                stmt.setString(4,cliente.getCorreo());

                stmt.executeUpdate();
            }
            c.close();
        }
    }

    @Override
    public List<Cliente> cargarClientes() throws Exception {
        List<Cliente> lista = new ArrayList<>();

        try (Connection c = Conexion.conectar()){

            String sql = "SELECT rut, nombre_completo, telefono, correo "
                    + "FROM cliente ORDER BY rut ASC";

            PreparedStatement stmt = c.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()){

                String rut = rs.getString("rut");
                String nombre_completo = rs.getString("nombre_completo");
                String telefono = rs.getString("telefono");
                String correo = rs.getString("correo");

                Cliente cliente;

                cliente = new Cliente (rut,nombre_completo,telefono,correo);

                lista.add(cliente);
            }
            c.close();
        }
        return lista;
    }

    @Override
    public void guardarCliente(Cliente cliente) throws SQLException {

        try (Connection c = Conexion.conectar()){
            String sql = "INSERT INTO cliente "
                    +"(rut,nombre_completo,telefono,correo) "
                    + "VALUES (?,?,?,?)";

            PreparedStatement stmt = c.prepareStatement(sql);

            stmt.setString(1,cliente.getRut());
            stmt.setString(2,cliente.getNombreCompleto());
            stmt.setString(3,cliente.getTelefono());
            stmt.setString(4,cliente.getCorreo());

            stmt.executeUpdate();
            c.close();
        }

    }

    @Override
    public void actualizarCliente(Cliente cliente) throws Exception {

        try (Connection c = Conexion.conectar()){
            String sql = "UPDATE cliente "
                    + "SET nombre_completo = ?, telefono = ?, correo = ? "
                    + "WHERE rut = ?";

            PreparedStatement stmt = c.prepareStatement(sql);

            stmt.setString(1,cliente.getNombreCompleto());
            stmt.setString(2,cliente.getTelefono());
            stmt.setString(3, cliente.getCorreo());

            stmt.setString(4, cliente.getRut());

            stmt.executeUpdate();

            c.close();
        }


    }

    @Override
    public void borrarCliente(Cliente cliente) throws Exception {

        try (Connection c = Conexion.conectar()){
            String sql = "DELETE FROM cliente WHERE rut = ?";

            PreparedStatement ps = c.prepareStatement(sql);

            ps.setString(1, cliente.getRut());
            ps.executeUpdate();
            c.close();
        }

    }
}
