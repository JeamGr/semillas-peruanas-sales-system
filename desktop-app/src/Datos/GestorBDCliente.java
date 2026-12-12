package Datos;

import Modelo.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class GestorBDCliente {

    ConexionBD sql = new ConexionBD();

    public boolean existeCliente(String nombreORazonSocial, String dniORuc) {
        String consulta;
        if (dniORuc.length() == 8) {
            consulta = "SELECT COUNT(*) FROM clientes WHERE nombre_razonsocial = ? AND dni = ?";
        } else {
            consulta = "SELECT COUNT(*) FROM clientes WHERE nombre_razonsocial = ? AND ruc = ?";
        }
        try (Connection cn = sql.Conectar(); PreparedStatement ps = cn.prepareStatement(consulta)) {
            ps.setString(1, nombreORazonSocial);
            ps.setString(2, dniORuc);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al verificar cliente. Informe al administrador.\n" + e.getMessage());
            System.err.println("Error al verificar existencia de cliente:");
            e.printStackTrace();
        }
        return false;
    }

    public boolean existeClienteAlEditar(String nombreORazon, String dniORuc, int idCliente) {
        String consulta;
        if (dniORuc.length() == 8) {
            consulta = "SELECT COUNT(*) FROM clientes WHERE (nombre_razonsocial = ? AND dni = ?) AND id_cliente <> ?";
        } else {
            consulta = "SELECT COUNT(*) FROM clientes WHERE (nombre_razonsocial = ? AND ruc = ?) AND id_cliente <> ?";
        }
        try (Connection cn = sql.Conectar(); PreparedStatement ps = cn.prepareStatement(consulta)) {
            ps.setString(1, nombreORazon);
            ps.setString(2, dniORuc);
            ps.setInt(3, idCliente);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
            }
        } catch (SQLException e) {
            System.err.println("Error al verificar existencia de cliente mientras se edita:");
            e.printStackTrace();
        }
        return false;
    }

    public boolean GuardarCliente(Cliente cliente) {
        String consulta = "INSERT INTO clientes(nombre_razonsocial, dni, ruc, direccion, telefono) VALUES (?, ?, ?, ?, ?)";

        try (Connection cn = sql.Conectar(); PreparedStatement ps = cn.prepareStatement(consulta)) {
            ps.setString(1, cliente.getNombreRazonSocial());
            ps.setString(2, cliente.getDni());
            ps.setString(3, cliente.getRuc());
            ps.setString(4, cliente.getDireccion());
            ps.setString(5, cliente.getTelefono());

            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Cliente guardado correctamente.");
            return true;

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar cliente. Informe al administrador.\n" + e.getMessage());
            System.err.println("Error al guardar el cliente:");
            e.printStackTrace();
        }
        return false;
    }

    public boolean ActualizarCliente(Cliente cliente) {
        String consulta = "UPDATE clientes SET nombre_razonsocial = ?, dni = ?, ruc = ?, direccion = ?,telefono=? WHERE id_cliente = ?";

        int filasAfectadas;

        try (Connection cn = sql.Conectar(); PreparedStatement ps = cn.prepareStatement(consulta);) {

            ps.setString(1, cliente.getNombreRazonSocial());
            ps.setString(2, cliente.getDni());
            ps.setString(3, cliente.getRuc());
            ps.setString(4, cliente.getDireccion());
            ps.setString(5, cliente.getTelefono());
            ps.setInt(6, cliente.getId_cliente());

            filasAfectadas = ps.executeUpdate();

            if (filasAfectadas > 0) {
                JOptionPane.showMessageDialog(null, "Cliente actualizado correctamente.");
                return true;
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró ningún cliente con el ID especificado para actualizar.");
                return false;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar cliente. Informe al administrador.\n" + e.getMessage());
            System.err.println("Error al actualizar el cliente:");
            e.printStackTrace();
            return false;
        }
    }

    public void actualizarTablaClienteDesdeBD(DefaultTableModel modelo) {
        modelo.setRowCount(0);
        String consulta = "SELECT * FROM clientes";

        try (Connection cn = sql.Conectar(); PreparedStatement ps = cn.prepareStatement(consulta)) {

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
            System.err.println("Error al actualizar la tabla cliente:");
            e.printStackTrace();
        }
    }

    public void mostrarBusquedaTablaClienteDesdeBD(DefaultTableModel modelo,
            Object buscar, String nombreColumna) {

        modelo.setRowCount(0);
        String consulta = "SELECT * FROM clientes WHERE " + nombreColumna + " = ?";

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
            System.err.println("Error al actualizar la tabla busqueda:");
            e.printStackTrace();
        }
    }
    public void EliminarClientePorId(int id){
        String consulta = "DELETE FROM clientes WHERE id_cliente = ?";
        try (Connection cn = sql.Conectar();
           PreparedStatement ps = cn.prepareStatement(consulta)) {
            ps.setInt(1, id);
            
            int filasAfectadas = ps.executeUpdate();
           
            if (filasAfectadas == 0) {
                JOptionPane.showMessageDialog(null, "No se encontró ningún registro en clientes con ese ID.");
                return;
            }
            
            JOptionPane.showMessageDialog(null, "Eliminado correctamente de clientes.");
            
        } catch (SQLException e) {
            System.err.println("Error al eliminar un cliente por id");
            e.printStackTrace();
        }
    }
    public boolean verificarClienteEnBD(Object Buscar, String nombreColumna) {

        String consulta = "SELECT COUNT(*) FROM clientes WHERE " + nombreColumna + " = ?";

        try (Connection cn = sql.Conectar(); PreparedStatement ps = cn.prepareStatement(consulta)) {

            ps.setObject(1, Buscar);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt(1) > 0;

                }
            }

        } catch (SQLException e) {
            System.err.println("Error al verificar el cliente en la base de datos");
            e.printStackTrace();
        }
        return false;
    }

    public List<Cliente> DevolverClientes() {
        String consulta = "SELECT id_cliente, nombre_razonsocial, dni, ruc, direccion, telefono FROM clientes";
        List<Cliente> lista = new ArrayList<>();
        try (Connection cn = sql.Conectar(); PreparedStatement ps = cn.prepareStatement(consulta); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id_cliente");
                String nombre = rs.getString("nombre_razonsocial");
                String dni = rs.getString("dni");
                String ruc = rs.getString("ruc");
                String direccion = rs.getString("direccion");
                String telefono = rs.getString("telefono");

                Cliente cliente = new Cliente(id, nombre, dni, ruc, direccion, telefono);
                lista.add(cliente);

            }
            return lista;

        } catch (SQLException e) {
            System.err.println("Error al devolver los clientes:");
            e.printStackTrace();
            return null;
        }

    }
}
