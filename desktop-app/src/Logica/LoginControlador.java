package Logica;

import Modelo.Empleado;
import Modelo.Sesion;
import Vista.FrmPrincipalAdministrador;
import Sistema.Gui.Vendedor.FrmPrincipalUsuario;
import Datos.GestorBDLogin;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

public class LoginControlador {

    GestorBDLogin gestorLogin = new GestorBDLogin();

    public void IniciarSesion(String usuarioTexto, String contraseñaTexto, JLabel AdvertenciaUsuario, JLabel AdvertenciaContraseña, JFrame VistaActual) {

        if (!VerificarCasillas(usuarioTexto, contraseñaTexto, AdvertenciaUsuario, AdvertenciaContraseña)) {
            return;
        }
        Empleado empleado = gestorLogin.Login(usuarioTexto, contraseñaTexto);

        if (empleado == null) {
            return;
        }

        Sesion.empleadoLogueado = empleado;
        VerificarRol(empleado.getRol(), VistaActual);
    }

    private boolean VerificarCasillas(String usuario, String contraseña, JLabel advertenciaUsuario, JLabel advertenciaContraseña) {
        boolean camposValidos = true;

        advertenciaUsuario.setText("");
        advertenciaContraseña.setText("");

        if (usuario.isEmpty()) {
            advertenciaUsuario.setText("*Rellenar esta casilla");
            camposValidos = false;
        }

        if (contraseña.isEmpty()) {
            advertenciaContraseña.setText("*Rellenar esta casilla");
            camposValidos = false;
        }

        return camposValidos;

    }

    private void VerificarRol(String rol, JFrame vistaActual) {
        vistaActual.dispose();

        JFrame nuevaVista;

        switch (rol) {
            case "Administrador" ->
                nuevaVista = new FrmPrincipalAdministrador();
            case "Vendedor" ->
                nuevaVista = new FrmPrincipalUsuario();
            default -> {
                JOptionPane.showMessageDialog(null, "Rol no reconocido: " + rol);
                return;
            }
        }
        nuevaVista.setVisible(true);
    }
}
