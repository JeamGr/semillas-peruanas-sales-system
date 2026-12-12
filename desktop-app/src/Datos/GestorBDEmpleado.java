package Datos;

import Modelo.Empleado;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class GestorBDEmpleado {

    ConexionBD sql = new ConexionBD();

    public boolean guardarEmpleadoBD(Empleado empleado) {

        String consulta = "INSERT INTO usuarios(nombre,apellido,nombre_usuario,clave,rol) VALUES (?, ?, ?, ?,?)";

        try (Connection cn = sql.Conectar(); PreparedStatement ps = cn.prepareStatement(consulta)) {

            ps.setString(1, empleado.getNombre());
            ps.setString(2, empleado.getApellido());
            ps.setString(3, empleado.getUsuario());
            ps.setString(4, empleado.getClave());
            ps.setString(5, empleado.getRol());

            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.err.println("Error al guardar empleado:");
            e.printStackTrace();
        }
        return false;
    }

    public boolean actualizarEmpleado(Empleado empleado) {

        String consulta = "UPDATE usuarios SET nombre = ?, apellido = ?, nombre_usuario=?, clave=?, rol=? WHERE id_empleado =?";
        int filasAfectadas;

        try (Connection cn = sql.Conectar(); PreparedStatement ps = cn.prepareStatement(consulta)) {
            ps.setString(1, empleado.getNombre());
            ps.setString(2, empleado.getApellido());
            ps.setString(3, empleado.getUsuario());
            ps.setString(4, empleado.getClave());
            ps.setString(5, empleado.getRol());
            ps.setInt(6, empleado.getId());

            filasAfectadas = ps.executeUpdate();

            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(null, "empleado actualizado correctamente.");
                return true;
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró ningún empleado con el ID especificado para actualizar.");
                return false;
            }
        } catch (SQLException e) {
            System.err.println("Error al actualizar empleado:");
            e.printStackTrace();
        }
        return false;
    }
    public boolean eliminarEmpleadoConId(int id){
        String consulta = "DELETE FROM usuarios WHERE id_empleado = ?";
        try (Connection cn = sql.Conectar();PreparedStatement ps = cn.prepareStatement(consulta)) {
            ps.setInt(1, id);
            
            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(null, "empleado actualizado correctamente.");
                return true;
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró ningún empleado con el ID especificado para actualizar.");
                return false;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.getMessage());
        }
        return false;
    }

    public boolean existeEmpleadoEnBD(Object Buscar, String nombreColumna) {

        String consulta = "SELECT COUNT(*) FROM usuarios WHERE " + nombreColumna + " = ?";

        try (Connection cn = sql.Conectar(); PreparedStatement ps = cn.prepareStatement(consulta)) {

            ps.setObject(1, Buscar);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al verificar empleado:");
            e.printStackTrace();
        }
        return false;
    }
    public boolean existeEmpleadoEnBDAlEditar(Object Buscar, String nombreColumna,int id) {

        String consulta = "SELECT COUNT(*) FROM usuarios WHERE " + nombreColumna + " = ? AND id_empleado <> ?";

        try (Connection cn = sql.Conectar(); PreparedStatement ps = cn.prepareStatement(consulta)) {

            ps.setObject(1, Buscar);
            ps.setInt(2, id);
            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }

        } catch (SQLException e) {
            System.err.println("Error al verificar empleado:");
            e.printStackTrace();
        }
        return false;
    }

    public void actualizarTablaDesdeBD(DefaultTableModel modelo) {
        modelo.setRowCount(0);
        String consulta = "SELECT * FROM usuarios";

        try (Connection cn = sql.Conectar();PreparedStatement ps = cn.prepareStatement(consulta)) {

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
            System.err.println("Error al actualizar la tabla del empleado:");
            e.printStackTrace();
        }
    }

    public void MostrarBusquedaEmpleado(DefaultTableModel modelo,
             Object buscar, String nombreColumna) {

        modelo.setRowCount(0);
        String consulta = "SELECT * FROM usuarios WHERE " + nombreColumna + " = ?";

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
            System.err.println("Error al actualizar la tabla del empleado:");
            e.printStackTrace();
        }
    }
}
