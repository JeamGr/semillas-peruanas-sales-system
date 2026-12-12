package Datos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class GestorBDSistemaPrincipal {

    ConexionBD sql = new ConexionBD();
    Connection cn = sql.Conectar();

    public boolean VerificarEnBD(Object Buscar, String nombreTabla, String nombreColumna) {

        String consulta = "SELECT COUNT(*) FROM " + nombreTabla + " WHERE " + nombreColumna + " = ?";

        try (PreparedStatement ps = cn.prepareStatement(consulta)) {

            ps.setObject(1, Buscar);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1) > 0;

                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
        return false;
    }

    public void actualizarTablaDesdeBD(DefaultTableModel modelo, String nombreTabla) {
        modelo.setRowCount(0);
        String consulta = "SELECT * FROM " + nombreTabla;

        try (PreparedStatement ps = cn.prepareStatement(consulta)) {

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
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    public void MostrarBusquedaTablaDesdeBD(DefaultTableModel modelo,
            String nombreTabla, Object buscar, String nombreColumna) {

        modelo.setRowCount(0);
        String consulta = "SELECT * FROM " + nombreTabla + " WHERE " + nombreColumna + " = ?";

        try (PreparedStatement ps = cn.prepareStatement(consulta)) {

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
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
    }

    public void EliminarConID(int id, String nombreTabla, String nombreColumna) {
        String consulta = "DELETE FROM " + nombreTabla + " WHERE " + nombreColumna + " = ?";
        try (PreparedStatement ps = cn.prepareStatement(consulta)) {
            ps.setInt(1, id);
            
            int filasAfectadas = ps.executeUpdate();
           
            if (filasAfectadas == 0) {
                JOptionPane.showMessageDialog(null, "No se encontró ningún registro en " + nombreTabla + " con ese ID.");
                return;
            }
            
            JOptionPane.showMessageDialog(null, "Eliminado correctamente de " + nombreTabla + ".");
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar: " + e.getMessage());
        }
    }
}
    