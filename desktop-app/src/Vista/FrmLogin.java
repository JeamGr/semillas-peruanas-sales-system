package Vista;

import Logica.LoginControlador;
import zimagenes.ControladorImagen;

public class FrmLogin extends javax.swing.JFrame {

    LoginControlador loginControlador;
    ControladorImagen controladorImagen;
    public FrmLogin() {
        initComponents();
        loginControlador=new LoginControlador();
        controladorImagen = new ControladorImagen();
        setIconImage(controladorImagen.getIconImage());
        txtpfContraseña.setEchoChar('•');
        txtUsuario.requestFocus();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        plFondo = new javax.swing.JPanel();
        lblTitulo = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        txtpfContraseña = new javax.swing.JPasswordField();
        btnIniciarSesion = new javax.swing.JButton();
        chbVer = new javax.swing.JCheckBox();
        lbl_usuario = new javax.swing.JLabel();
        lbl_im_con = new javax.swing.JLabel();
        lbl_logo_sem = new javax.swing.JLabel();
        lblAdvertenciaUsuario = new javax.swing.JLabel();
        lblAdvertenciaContraseña = new javax.swing.JLabel();
        lbl_im_usu = new javax.swing.JLabel();
        lb_contraseña = new javax.swing.JLabel();
        lbl_Fondo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Acceso al Sistema");
        setResizable(false);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        plFondo.setBackground(new java.awt.Color(255, 255, 255));
        plFondo.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        lblTitulo.setFont(new java.awt.Font("Bookman Old Style", 1, 24)); // NOI18N
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("Iniciar Sesión");
        plFondo.add(lblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 70, 210, -1));

        txtUsuario.setBackground(new java.awt.Color(251, 239, 166));
        txtUsuario.setFont(new java.awt.Font("Roboto Light", 0, 12)); // NOI18N
        txtUsuario.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        plFondo.add(txtUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 150, 250, 40));

        txtpfContraseña.setBackground(new java.awt.Color(251, 239, 166));
        txtpfContraseña.setFont(new java.awt.Font("Roboto Light", 0, 12)); // NOI18N
        txtpfContraseña.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        plFondo.add(txtpfContraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 250, 250, 40));

        btnIniciarSesion.setBackground(new java.awt.Color(255, 204, 51));
        btnIniciarSesion.setFont(new java.awt.Font("Roboto Medium", 1, 14)); // NOI18N
        btnIniciarSesion.setText("ENTRAR");
        btnIniciarSesion.setBorder(null);
        btnIniciarSesion.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnIniciarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIniciarSesionActionPerformed(evt);
            }
        });
        plFondo.add(btnIniciarSesion, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 360, 160, 43));

        chbVer.setBackground(new java.awt.Color(255, 255, 255));
        chbVer.setFont(new java.awt.Font("Roboto Medium", 1, 14)); // NOI18N
        chbVer.setText("Ver contraseña");
        chbVer.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        chbVer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chbVerActionPerformed(evt);
            }
        });
        plFondo.add(chbVer, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 310, -1, -1));

        lbl_usuario.setBackground(new java.awt.Color(255, 255, 255));
        lbl_usuario.setFont(new java.awt.Font("Roboto Light", 1, 14)); // NOI18N
        lbl_usuario.setText("USUARIO:");
        plFondo.add(lbl_usuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 120, -1, -1));

        lbl_im_con.setFont(new java.awt.Font("Roboto Light", 1, 14)); // NOI18N
        lbl_im_con.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zImagenes_Login/Icono_Contraseña.png"))); // NOI18N
        plFondo.add(lbl_im_con, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 260, -1, -1));

        lbl_logo_sem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zImagenes_Login/Logo_Semillas.png"))); // NOI18N
        lbl_logo_sem.setText("jLabel6");
        plFondo.add(lbl_logo_sem, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 0, 130, -1));

        lblAdvertenciaUsuario.setForeground(new java.awt.Color(204, 0, 0));
        plFondo.add(lblAdvertenciaUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 120, 70, 20));

        lblAdvertenciaContraseña.setForeground(new java.awt.Color(204, 0, 0));
        plFondo.add(lblAdvertenciaContraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 220, 40, 20));

        lbl_im_usu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zImagenes_Login/Icono_Usuario.png"))); // NOI18N
        plFondo.add(lbl_im_usu, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 160, -1, -1));

        lb_contraseña.setFont(new java.awt.Font("Roboto Light", 1, 14)); // NOI18N
        lb_contraseña.setText("CONTRASEÑA:");
        plFondo.add(lb_contraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 220, -1, -1));

        getContentPane().add(plFondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 50, 390, 440));

        lbl_Fondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zImagenes_Login/Fondo_R.PNG"))); // NOI18N
        lbl_Fondo.setText("jLabel3");
        getContentPane().add(lbl_Fondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 490, 540));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void btnIniciarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIniciarSesionActionPerformed
        String usuario=txtUsuario.getText().trim();
        String contraseña=txtpfContraseña.getText().trim();
        loginControlador.IniciarSesion(usuario, contraseña, lblAdvertenciaUsuario, lblAdvertenciaContraseña,this);
    }//GEN-LAST:event_btnIniciarSesionActionPerformed

    private void chbVerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chbVerActionPerformed
        if (chbVer.isSelected()) {
            txtpfContraseña.setEchoChar((char) 0);
        } else {
            txtpfContraseña.setEchoChar('•');
        }
    }//GEN-LAST:event_chbVerActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnIniciarSesion;
    private javax.swing.JCheckBox chbVer;
    private javax.swing.JLabel lb_contraseña;
    private javax.swing.JLabel lblAdvertenciaContraseña;
    private javax.swing.JLabel lblAdvertenciaUsuario;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lbl_Fondo;
    private javax.swing.JLabel lbl_im_con;
    private javax.swing.JLabel lbl_im_usu;
    private javax.swing.JLabel lbl_logo_sem;
    private javax.swing.JLabel lbl_usuario;
    private javax.swing.JPanel plFondo;
    private javax.swing.JTextField txtUsuario;
    private javax.swing.JPasswordField txtpfContraseña;
    // End of variables declaration//GEN-END:variables
}
