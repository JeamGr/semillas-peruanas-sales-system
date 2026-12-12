package Datos;

import Modelo.Producto;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class GestorBDProducto {

    ConexionBD sql = new ConexionBD();

    public boolean existeProducto(String nombre, int idPresentacion) {
        String consulta = "SELECT COUNT(*) FROM productos WHERE nombre = ? AND id_presentacion = ?";

        try (Connection cn = sql.Conectar(); PreparedStatement ps = cn.prepareStatement(consulta)) {

            ps.setString(1, nombre);
            ps.setInt(2, idPresentacion);
            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1) > 0;

                }
            }

        } catch (SQLException e) {
            System.err.println("Error al verificar la existencia del producto:");
            e.printStackTrace();
        }
        return false;
    }

    public boolean existeProductoAlEditar(String nombre, int idPresentacion, int idProducto) {
        String consulta = "SELECT COUNT(*) FROM productos WHERE nombre = ? AND id_presentacion = ? AND id_producto <> ?";
        try (Connection cn = sql.Conectar(); PreparedStatement ps = cn.prepareStatement(consulta)) {
            ps.setString(1, nombre);
            ps.setInt(2, idPresentacion);
            ps.setInt(3, idProducto);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            System.err.println("Error al verificar la existencia del producto mientras se edita");
            e.printStackTrace();
        }
        return false;
    }

    public void guardarProductoBD(Producto producto) {
        String consulta = "INSERT INTO productos(nombre, id_presentacion, precio_unitario, stock) VALUES (?, ?, ?, ?)";

        try (Connection cn = sql.Conectar(); PreparedStatement ps = cn.prepareStatement(consulta)) {
            ps.setString(1, producto.getNombre());
            ps.setInt(2, producto.getId_presentacion());
            ps.setDouble(3, producto.getPrecio_unitario());
            ps.setInt(4, producto.getStock());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Producto guardado correctamente.");

        } catch (SQLException e) {
            System.err.println("Error al guardar el producto");
            e.printStackTrace();
        }
    }

    public void EliminarProductoConID(int id, String nombreColumna) {
        String consulta = "DELETE FROM productos WHERE " + nombreColumna + " = ?";
        try (Connection cn = sql.Conectar();PreparedStatement ps = cn.prepareStatement(consulta)) {
            ps.setInt(1, id);
            
            int filasAfectadas = ps.executeUpdate();
           
            if (filasAfectadas == 0) {
                JOptionPane.showMessageDialog(null, "No se encontró ningún registro en productos con ese ID.");
                return;
            }
            
            JOptionPane.showMessageDialog(null, "Eliminado correctamente de productos.");
            
        } catch (SQLException e) {
            System.err.println("Error al eliminar el producto con id");
            e.printStackTrace();
        }
    }
    public boolean VerificarProductoEnBD(Object Buscar, String nombreColumna) {

        String consulta = "SELECT COUNT(*) FROM WHERE productos" + nombreColumna + " = ?";

        try (Connection cn = sql.Conectar(); PreparedStatement ps = cn.prepareStatement(consulta)) {

            ps.setObject(1, Buscar);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al verificar productos");
            e.printStackTrace();
        }
        return false;
    }

    public void actualizarProducto(Producto producto) {
        String consulta = "UPDATE productos SET nombre = ?, id_presentacion = ?, precio_unitario = ?, stock = ? WHERE id_producto = ?";

        int filasAfectadas;

        try (Connection cn = sql.Conectar(); PreparedStatement ps = cn.prepareStatement(consulta)) {

            ps.setString(1, producto.getNombre());
            ps.setInt(2, producto.getId_presentacion());
            ps.setDouble(3, producto.getPrecio_unitario());
            ps.setInt(4, producto.getStock());
            ps.setInt(5, producto.getId_producto());

            filasAfectadas = ps.executeUpdate();

            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(null, "Producto actualizado correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró ningún producto con el ID especificado para actualizar.");
            }
        } catch (SQLException e) {
            System.err.println("Error al actualizar el producto");
            e.printStackTrace();
        }
    }

    public void actualizarTablaProductos(DefaultTableModel modelo) {
        modelo.setRowCount(0); // Limpiar tabla

        String consulta = """
                          SELECT p.id_producto, p.nombre, pr.nombre_presentacion, p.precio_unitario, p.stock
                          FROM productos p
                          JOIN presentaciones pr ON p.id_presentacion = pr.id_presentacion
                          """;

        try (Connection cn = sql.Conectar(); PreparedStatement ps = cn.prepareStatement(consulta); ResultSet rs = ps.executeQuery()) {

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
            System.err.println("Error al actualizar la tabla clientes");
            e.printStackTrace();
        }
    }

    public void mostrarBusquedaTablaProductosDesdeBD(DefaultTableModel modelo,
            Object buscar, String nombreColumna) {

        modelo.setRowCount(0);

        String consulta = "SELECT p.id_producto, p.nombre, pr.nombre_presentacion, p.precio_unitario, p.stock "
                + "FROM productos p "
                + "JOIN presentaciones pr ON p.id_presentacion = pr.id_presentacion "
                + "WHERE " + nombreColumna + " = ?";
        try (Connection cn = sql.Conectar(); PreparedStatement ps = cn.prepareStatement(consulta)) {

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
            System.err.println("Error al mostrar la busqueda en la tabla");
            e.printStackTrace();
        }
    }

    public List<Producto> devolverProductos() {
        String consulta = "SELECT p.id_producto, p.nombre,pr.nombre_presentacion ,p.id_presentacion, p.precio_unitario, p.stock "
                + "FROM productos AS p "
                + "JOIN presentaciones AS pr ON p.id_presentacion =  pr.id_presentacion ";
        List<Producto> lista = new ArrayList<>();
        try (Connection cn = sql.Conectar(); PreparedStatement ps = cn.prepareStatement(consulta); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id_producto");
                String nombre = rs.getString("nombre");
                String nombrePresentacion = rs.getString("nombre_presentacion");
                int id_presentacion = rs.getInt("id_presentacion");
                double precio = rs.getDouble("precio_unitario");
                int stock = rs.getInt("stock");

                Producto producto = new Producto(id, nombre, nombrePresentacion, id_presentacion, precio, stock);
                lista.add(producto);

            }

        } catch (Exception e) {
            System.err.println("Error devolver productos");
            e.printStackTrace();
        }

        return lista;
    }

    public void descontarStock(int idProducto, int cantidad) {
        String consulta = "UPDATE productos SET stock = stock - ? WHERE id_producto = ?";
        try (Connection cn = sql.Conectar(); PreparedStatement ps = cn.prepareStatement(consulta)) {
            ps.setInt(1, cantidad);
            ps.setInt(2, idProducto);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al descontar stock");
            e.printStackTrace();
        }
    }

    public void reponerStock(int idProducto, int cantidad) {
        String consulta = "UPDATE productos SET stock = stock + ? WHERE id_producto = ?";
        try (Connection cn = sql.Conectar(); PreparedStatement ps = cn.prepareStatement(consulta)) {
            ps.setInt(1, cantidad);
            ps.setInt(2, idProducto);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error al reponer stock");
            e.printStackTrace();
        }
    }
}
