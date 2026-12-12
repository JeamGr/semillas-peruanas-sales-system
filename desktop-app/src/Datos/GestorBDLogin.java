package Datos;

import Modelo.Empleado;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class GestorBDLogin {

    ConexionBD sql = new ConexionBD();
    Connection cn = sql.Conectar();

    public Empleado Login(String usuario , String clave) {
        String consulta = "SELECT id_empleado, nombre, apellido, rol FROM usuarios WHERE BINARY nombre_usuario= ? AND clave= ?";
        try (PreparedStatement ps = cn.prepareStatement(consulta)) {

            ps.setString(1, usuario);
            ps.setString(2, clave);

            try (ResultSet rs = ps.executeQuery();) {
                if (rs.next()) {
                    Empleado emp = new Empleado();
                    emp.setId(rs.getInt("id_empleado"));
                    emp.setNombre(rs.getString("nombre"));
                    emp.setApellido(rs.getString("apellido"));
                    emp.setRol(rs.getString("rol"));
                    emp.setUsuario(usuario);
                    emp.setClave(clave);
                    return emp;    
                } else {
                    JOptionPane.showMessageDialog(null, "Usuario o Contraseña incorrecta");
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
        }
        return null;
    } 
}
