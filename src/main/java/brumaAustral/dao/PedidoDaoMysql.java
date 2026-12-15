package brumaAustral.dao;

import brumaAustral.config.Conexion;
import brumaAustral.modelo.*;
import com.mysql.cj.x.protobuf.MysqlxPrepare;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class PedidoDaoMysql implements PedidoDao{

    private final List<Cliente> clientes;

    public PedidoDaoMysql(List<Cliente> clientes) {
        this.clientes = clientes;
    }

    private Cliente buscarCliente(String rut) {
        for(Cliente c : clientes) {
            if (c.getRut().equals(rut)){
                return c;
            }
        }
        return null;
    }


    @Override
    public void guardarPedidos(List<PedidoCafe> listaPedidos) throws Exception {
        try (Connection c = Conexion.conectar()) {
            String sql = "INSERT INTO pedido "
                    + "(codigo,tipo,variedad,origen,intensidad,estado,"
                    + "rut_cliente,gramos,nivel_tueste,cantidad_bolsas,"
                    + "tipo_molienda,cantidad_cajas,compatibilidad)"
                    + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement stmt = c.prepareStatement(sql);

            for (PedidoCafe pedido : listaPedidos) {
                stmt.setString(1, pedido.getCodigo());
                stmt.setString(3, pedido.getVariedad());
                stmt.setString(4, pedido.getOrigen().name());
                stmt.setInt(5, pedido.getIntensidad());
                stmt.setString(6, pedido.getEstado().name());
                stmt.setString(7, pedido.getCliente().getRut());

                if (pedido instanceof CafeGrano) {
                    stmt.setString(2, "Cafe_Grano");
                    stmt.setDouble(8, ((CafeGrano) pedido).getGramos());
                    stmt.setString(9, ((CafeGrano) pedido).getNivelTueste().name());
                    stmt.setNull(10, Types.INTEGER);
                    stmt.setNull(11, Types.VARCHAR);
                    stmt.setNull(12, Types.INTEGER);
                    stmt.setNull(13, Types.VARCHAR);

                } else if (pedido instanceof CafeMolido) {

                    stmt.setString(2, "Cafe_Molido");
                    stmt.setNull(8, Types.DOUBLE);
                    stmt.setNull(9, Types.VARCHAR);
                    stmt.setInt(10, ((CafeMolido) pedido).getCantidadBolsas());
                    stmt.setString(11, ((CafeMolido) pedido).getTipoMolienda().name());
                    stmt.setNull(12, Types.INTEGER);
                    stmt.setNull(13, Types.VARCHAR);

                } else if (pedido instanceof Capsulas) {

                    stmt.setString(2, "Capsulas");
                    stmt.setNull(8, Types.DOUBLE);
                    stmt.setNull(9, Types.VARCHAR);
                    stmt.setNull(10, Types.INTEGER);
                    stmt.setNull(11, Types.VARCHAR);
                    stmt.setInt(12, ((Capsulas) pedido).getCantidadCajas());
                    stmt.setString(13, ((Capsulas) pedido).getCompatibilidad().name());
                }
                stmt.executeUpdate();
            }
            c.close();
        }
    }






    @Override
    public List<PedidoCafe> cargarPedidos() throws Exception {
        List<PedidoCafe> lista = new ArrayList<>();

        try (Connection c = Conexion.conectar()) {
            String sql = "SELECT codigo,tipo,variedad,origen,intensidad,estado, "
                    + "rut_cliente,gramos,nivel_tueste,cantidad_bolsas, "
                    + "tipo_molienda,cantidad_cajas,compatibilidad "
                    + "FROM pedido ORDER BY codigo ASC";
            PreparedStatement stmt = c.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String codigo = rs.getString("codigo");
                String tipo = rs.getString("tipo");
                String variedad = rs.getString("variedad");
                Origen origen = Origen.valueOf(rs.getString("origen"));
                int intensidad = rs.getInt("intensidad");
                EstadoPedido estado = EstadoPedido.valueOf(rs.getString("estado"));
                Cliente cliente = buscarCliente(rs.getString("rut_cliente"));
                if (cliente == null) {
                    throw new ValidacionExcepcion("El pedido " + codigo + " tiene un cliente inexistente.");
                }

                PedidoCafe pedido;

                if ("Cafe_Grano".equalsIgnoreCase(tipo) || ("Café Grano".equalsIgnoreCase(tipo))){
                    double gramos = rs.getDouble("gramos");
                    NivelTueste nivel_tueste = NivelTueste.valueOf(rs.getString("nivel_tueste"));

                    pedido = new CafeGrano(codigo, variedad, origen, intensidad, estado, cliente, gramos, nivel_tueste);

                } else if ("Cafe_Molido".equalsIgnoreCase(tipo)|| ("Café Molido".equalsIgnoreCase(tipo)) ) {
                    int cantidad_bolsas = rs.getInt("cantidad_bolsas");
                    TipoMolienda tipo_molienda = TipoMolienda.valueOf(rs.getString("tipo_molienda"));

                    pedido = new CafeMolido(codigo, variedad, origen, intensidad, estado, cliente, cantidad_bolsas, tipo_molienda);
                } else if ("Capsulas".equalsIgnoreCase(tipo) || ("Cápsulas".equalsIgnoreCase(tipo))) {
                    int cantidad_cajas = rs.getInt("cantidad_cajas");
                    CompatibilidadCapsula compatibilidad = CompatibilidadCapsula.valueOf(rs.getString("compatibilidad"));

                    pedido = new Capsulas(codigo, variedad, origen, intensidad, estado, cliente, cantidad_cajas, compatibilidad);
                } else {
                    throw new ValidacionExcepcion("Tipo de Café desconocido en BD: " + tipo);
                }

                cliente.agregarPedido(pedido);
                lista.add(pedido);
            }
            c.close();
        }
        return lista;
    }

    @Override
    public void guardarPedido(PedidoCafe pedido) throws Exception {
        try (Connection c = Conexion.conectar()) {

            String sql = "INSERT INTO pedido "
                    + "(codigo,tipo,variedad,origen,intensidad,estado,"
                    + "rut_cliente,gramos,nivel_tueste,cantidad_bolsas,"
                    + "tipo_molienda,cantidad_cajas,compatibilidad)"
                    + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement stmt = c.prepareStatement(sql);

            stmt.setString(1, pedido.getCodigo());
            stmt.setString(3, pedido.getVariedad());
            stmt.setString(4, pedido.getOrigen().name());
            stmt.setInt(5, pedido.getIntensidad());
            stmt.setString(6, pedido.getEstado().name());
            stmt.setString(7, pedido.getCliente().getRut());

            if (pedido instanceof CafeGrano) {
                stmt.setString(2, "Cafe_Grano");
                stmt.setDouble(8, ((CafeGrano) pedido).getGramos());
                stmt.setString(9, ((CafeGrano) pedido).getNivelTueste().name());
                stmt.setNull(10, Types.INTEGER);
                stmt.setNull(11, Types.VARCHAR);
                stmt.setNull(12, Types.INTEGER);
                stmt.setNull(13, Types.VARCHAR);

            } else if (pedido instanceof CafeMolido) {

                stmt.setString(2, "Cafe_Molido");
                stmt.setNull(8, Types.DOUBLE);
                stmt.setNull(9, Types.VARCHAR);
                stmt.setInt(10, ((CafeMolido) pedido).getCantidadBolsas());
                stmt.setString(11, ((CafeMolido) pedido).getTipoMolienda().name());
                stmt.setNull(12, Types.INTEGER);
                stmt.setNull(13, Types.VARCHAR);

            } else if (pedido instanceof Capsulas) {

                stmt.setString(2, "Capsulas");
                stmt.setNull(8, Types.DOUBLE);
                stmt.setNull(9, Types.VARCHAR);
                stmt.setNull(10, Types.INTEGER);
                stmt.setNull(11, Types.VARCHAR);
                stmt.setInt(12, ((Capsulas) pedido).getCantidadCajas());
                stmt.setString(13, ((Capsulas) pedido).getCompatibilidad().name());
            }
            stmt.executeUpdate();
            c.close();
        }
    }

    @Override
    public void actualizarPedido(PedidoCafe pedido) throws Exception {
        try (Connection c = Conexion.conectar()) {

            String sql = "UPDATE pedido "
                    + "SET tipo = ?,variedad = ?,origen = ?,intensidad = ?,estado = ?, "
                    + "rut_cliente = ?,gramos = ?,nivel_tueste = ?,cantidad_bolsas = ?, "
                    + "tipo_molienda= ? ,cantidad_cajas= ?,compatibilidad = ? "
                    + "WHERE codigo = ?";

            PreparedStatement stmt = c.prepareStatement(sql);

            stmt.setString(2, pedido.getVariedad());
            stmt.setString(3, pedido.getOrigen().name());
            stmt.setInt(4, pedido.getIntensidad());
            stmt.setString(5, pedido.getEstado().name());
            stmt.setString(6, pedido.getCliente().getRut());

            if (pedido instanceof CafeGrano) {
                stmt.setString(1, "Cafe_Grano");
                stmt.setDouble(7, ((CafeGrano) pedido).getGramos());
                stmt.setString(8, ((CafeGrano) pedido).getNivelTueste().name());
                stmt.setNull(9, Types.INTEGER);
                stmt.setNull(10, Types.VARCHAR);
                stmt.setNull(11, Types.INTEGER);
                stmt.setNull(12, Types.VARCHAR);

            } else if (pedido instanceof CafeMolido) {

                stmt.setString(1, "Cafe_Molido");
                stmt.setNull(7, Types.DOUBLE);
                stmt.setNull(8, Types.VARCHAR);
                stmt.setInt(9, ((CafeMolido) pedido).getCantidadBolsas());
                stmt.setString(10, ((CafeMolido) pedido).getTipoMolienda().name());
                stmt.setNull(11, Types.INTEGER);
                stmt.setNull(12, Types.VARCHAR);

            } else if (pedido instanceof Capsulas) {

                stmt.setString(1, "Capsulas");
                stmt.setNull(7, Types.DOUBLE);
                stmt.setNull(8, Types.VARCHAR);
                stmt.setNull(9, Types.INTEGER);
                stmt.setNull(10, Types.VARCHAR);
                stmt.setInt(11, ((Capsulas) pedido).getCantidadCajas());
                stmt.setString(12, ((Capsulas) pedido).getCompatibilidad().name());
            }

                stmt.setString(13, pedido.getCodigo());

                stmt.executeUpdate();
                c.close();
            }
        }

    @Override
    public void borrarPedido(PedidoCafe pedido) throws Exception {

        try (Connection c = Conexion.conectar()){

            String sql = "DELETE FROM pedido WHERE codigo = ?";

            PreparedStatement ps = c.prepareStatement(sql);

            ps.setString(1, pedido.getCodigo());

            ps.executeUpdate();
            c.close();
        }
    }
}
