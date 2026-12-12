package Datos;

import Modelo.DetalleVenta;
import Modelo.Venta;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import java.sql.Statement;


public class GestorBDVenta {

    ConexionBD sql = new ConexionBD();
    

    public boolean VerificarVentaEnBD(Object Buscar, String nombreColumna) {
        String consulta = "SELECT COUNT(*) "
                + "FROM ventas v "
                + "JOIN clientes c ON v.id_cliente = c.id_cliente "
                + "WHERE " + nombreColumna + " = ?";

        try (Connection cn = sql.Conectar();PreparedStatement ps = cn.prepareStatement(consulta)) {
            ps.setObject(1, Buscar);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al verificar venta");
            e.printStackTrace();
        }
        return false;
    }

    public Venta guardarVenta(Venta venta) {
        String consulta = "INSERT INTO ventas(fecha,id_cliente,total) VALUES (?,?,?)";

        try (Connection cn = sql.Conectar();PreparedStatement ps = cn.prepareStatement(consulta, Statement.RETURN_GENERATED_KEYS)) {

            ps.setDate(1, venta.getFecha());
            ps.setInt(2, venta.getIdCliente());
            ps.setDouble(3, venta.getTotal());
            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        int idVentaGenerado = rs.getInt(1);
                        venta.setIdVenta(idVentaGenerado);
                    }
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al guardar venta");
            e.printStackTrace();
            return null;
        }
        return venta;
    }

    public void guardarDetalleVenta(DetalleVenta detalle) {
        String consulta = "INSERT INTO detalle_venta(id_venta,id_producto,"
                + "id_presentacion,cantidad,precio_unitario,subtotal) VALUES (?,?,?,?,?,?)";

        try (Connection cn = sql.Conectar();PreparedStatement ps = cn.prepareStatement(consulta);) {
            ps.setInt(1, detalle.getIdVenta());
            ps.setInt(2, detalle.getIdProducto());
            ps.setInt(3, detalle.getIdPresentacion());
            ps.setInt(4, detalle.getCantidad());
            ps.setDouble(5, detalle.getPrecioUnitario());
            ps.setDouble(6, detalle.getSubTotal());
            ps.executeUpdate();
            System.out.println("Se guardo el detalle de la venta correctamente");
        } catch (SQLException e) {
            System.err.println("Error al guardar el detalle de venta");
            e.printStackTrace();
        }
    }

    public void ActualizarTablaVenta(DefaultTableModel modelo) {
        modelo.setRowCount(0);
        String consulta = """
                        SELECT v.id_venta, v.fecha, c.nombre_razonsocial, v.total
                        FROM ventas v
                        JOIN clientes c ON v.id_cliente = c.id_cliente
                        ORDER BY v.id_venta ASC
                        """;
        try (Connection cn = sql.Conectar();PreparedStatement ps = cn.prepareStatement(consulta); ResultSet rs = ps.executeQuery()) {

            ResultSetMetaData meta = rs.getMetaData();
            int columnas = meta.getColumnCount();

            while (rs.next()) {
                Object[] fila = new Object[columnas];
                for (int i = 0; i < columnas; i++) {
                    fila[i] = rs.getObject(i + 1);
                }
                modelo.addRow(fila);
            }
        } catch (SQLException e) {
            System.err.println("Error al actualizar la tabla venta");
            e.printStackTrace();
        }
    }

    public void mostrarBusquedaTablaVentaDesdeBD(DefaultTableModel modelo,
            Object buscar, String nombreColumna) {
        String consulta = "SELECT v.id_venta, v.fecha, c.nombre_razonsocial, v.total "
                + "FROM ventas v "
                + "JOIN clientes c ON v.id_cliente = c.id_cliente "
                + "WHERE " + nombreColumna + " = ?";
        modelo.setRowCount(0);
        try (Connection cn = sql.Conectar();PreparedStatement ps = cn.prepareStatement(consulta)) {

            ps.setObject(1, buscar);

            try (ResultSet rs = ps.executeQuery()) {

                ResultSetMetaData meta = rs.getMetaData();
                int columnas = meta.getColumnCount();

                while (rs.next()) {
                    Object[] fila = new Object[columnas];
                    for (int i = 0; i < columnas; i++) {
                        fila[i] = rs.getObject(i + 1);
                    }
                    modelo.addRow(fila);
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al mostrar la busqueda en la tabla venta");
            e.printStackTrace();
        }

    }

    public void ActualizarTablaDetalleVentaXIdVenta(DefaultTableModel modelo, int idVenta) {
        modelo.setRowCount(0);
        String consulta = """
                        SELECT dv.id_detalle, dv.id_producto, dv.id_presentacion,p.nombre,pr.nombre_presentacion, dv.cantidad, dv.precio_unitario, dv.subtotal 
                        FROM detalle_venta dv
                        JOIN productos p ON dv.id_producto = p.id_producto
                        JOIN Presentaciones pr ON dv.id_presentacion = pr.id_presentacion
                        WHERE id_venta = ?
                        """;
        try (Connection cn = sql.Conectar();PreparedStatement ps = cn.prepareStatement(consulta);) {
            ps.setInt(1, idVenta);
            try (ResultSet rs = ps.executeQuery()) {
                ResultSetMetaData meta = rs.getMetaData();
                int columnas = meta.getColumnCount();

                while (rs.next()) {
                    Object[] fila = new Object[columnas];
                    for (int i = 0; i < columnas; i++) {
                        fila[i] = rs.getObject(i + 1);
                    }
                    modelo.addRow(fila);
                }
            }
        } catch (SQLException e) {
           System.err.println("Error al actualizar la tabla detalle de venta:");
            e.printStackTrace();
        }
    }

    public void ActualizarVenta(Venta venta) {
        String consulta = "UPDATE ventas SET id_cliente = ?, total=? WHERE id_venta = ?";
        int filasAfectadas;

        try (Connection cn = sql.Conectar();PreparedStatement ps = cn.prepareStatement(consulta)) {

            ps.setInt(1, venta.getIdCliente());
            ps.setDouble(2, venta.getTotal());
            ps.setInt(3, venta.getIdVenta());

            filasAfectadas = ps.executeUpdate();

            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(null, "venta actualizada correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró ningún cliente con el ID especificado para actualizar.");
            }
        } catch (SQLException e) {
            System.err.println("Error al actualizar venta:");
            e.printStackTrace();
        }

    }

    public void ActualizarDetalleVenta(DetalleVenta detalle) {
        String consulta = """
                          UPDATE detalle_venta
                          SET id_producto = ?, id_presentacion = ?, cantidad = ?, precio_unitario = ?, subtotal = ?
                          WHERE id_detalle = ?
                          """;
        try (Connection cn = sql.Conectar();PreparedStatement ps = cn.prepareStatement(consulta)) {
            ps.setInt(1, detalle.getIdProducto());
            ps.setInt(2, detalle.getIdPresentacion());
            ps.setInt(3, detalle.getCantidad());
            ps.setDouble(4, detalle.getPrecioUnitario());
            ps.setDouble(5, detalle.getSubTotal());
            ps.setInt(6, detalle.getIdDetalle());
            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("Detalle de venta actualizado correctamente");
            } else {
                System.out.println("No se encontro el detalle para actulizar");
            }
        } catch (SQLException e) {
            System.err.println("Error al actualizar el detalle de venta");
            e.printStackTrace();
        }
    }

    public void EliminarVenta(int idVenta) {
        String consulta = "DELETE FROM  ventas WHERE id_venta = ?";
        try (Connection cn = sql.Conectar();PreparedStatement ps = cn.prepareStatement(consulta)) {
            ps.setInt(1, idVenta);

            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas == 0) {
                JOptionPane.showMessageDialog(null, "No se elimino ni una venta con esa ID.");
                return;
            }

            JOptionPane.showMessageDialog(null, "Eliminado correctamente.");
        } catch (SQLException e) {
            System.err.println("Error al eliminar venta:");
            e.printStackTrace();
        }
    }

    public void EliminarDetalleVenta(int idDetalle) {
        String consulta = "DELETE FROM detalle_venta WHERE id_detalle = ?";

        try (Connection cn = sql.Conectar();PreparedStatement ps = cn.prepareStatement(consulta)) {
            ps.setInt(1, idDetalle);
            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas == 0) {
                JOptionPane.showMessageDialog(null, "No se elimino ni una venta con esa ID.");
                return;
            }

            JOptionPane.showMessageDialog(null, "Eliminado correctamente.");
        } catch (SQLException e) {
            System.err.println("Error al eliminar el detalle de la venta:");
            e.printStackTrace();
        }
    }

    public List<DetalleVenta> obtenerDetalleVentaPorIdVenta(int idVenta) {
        List<DetalleVenta> lista = new ArrayList<>();
        String consulta = "SELECT id_detalle, id_producto, id_presentacion, cantidad, precio_unitario, subtotal FROM detalle_venta WHERE id_venta = ?";

        try (Connection cn = sql.Conectar();
                PreparedStatement ps = cn.prepareStatement(consulta)) {
            ps.setInt(1, idVenta);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                DetalleVenta detalle = new DetalleVenta();
                detalle.setIdDetalle(rs.getInt("id_detalle"));
                detalle.setIdProducto(rs.getInt("id_producto"));
                detalle.setIdPresentacion(rs.getInt("id_presentacion"));
                detalle.setCantidad(rs.getInt("cantidad"));
                detalle.setPrecioUnitario(rs.getDouble("precio_unitario"));
                detalle.setSubTotal(rs.getDouble("subtotal"));

                lista.add(detalle);
            }
        } catch (SQLException e) {
            System.err.println("Error al obtener el detalle de la venta por id");
            e.printStackTrace();
        }

        return lista;
    }
}
