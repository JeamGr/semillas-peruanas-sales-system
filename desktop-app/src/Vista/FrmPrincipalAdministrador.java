package Vista;

import Modelo.Sesion;
import java.awt.BorderLayout;
import java.awt.Image;
import java.awt.Toolkit;
import javax.swing.JOptionPane;
import javax.swing.UIManager;

public class FrmPrincipalAdministrador extends javax.swing.JFrame {

    public FrmPrincipalAdministrador() {
        initComponents();
        setIconImage(getIconImage());
        MostrarBienvenida();
        UIManager.put("OptionPane.yesButtonText", "Sí");
        UIManager.put("OptionPane.noButtonText", "No");
    }

    @Override
    public Image getIconImage() {
        Image retValue = Toolkit.getDefaultToolkit().getImage(ClassLoader.getSystemResource("zimagenes/trigo.png"));
        return retValue;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        pGeneral = new javax.swing.JPanel();
        lbl_Logo1 = new javax.swing.JLabel();
        lblBienvenida = new javax.swing.JLabel();
        jP_Bienvenido = new javax.swing.JPanel();
        txtCerrarSesion = new javax.swing.JButton();
        jP_Menu = new javax.swing.JPanel();
        btnRegistro = new javax.swing.JButton();
        btnRegistrodeVentas = new javax.swing.JButton();
        btnFactura1 = new javax.swing.JButton();
        btnFactura = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Panel Administrador");
        setResizable(false);

        jPanel1.setBackground(new java.awt.Color(248, 149, 8));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        pGeneral.setBackground(new java.awt.Color(255, 255, 255));
        pGeneral.setPreferredSize(new java.awt.Dimension(700, 600));

        javax.swing.GroupLayout pGeneralLayout = new javax.swing.GroupLayout(pGeneral);
        pGeneral.setLayout(pGeneralLayout);
        pGeneralLayout.setHorizontalGroup(
            pGeneralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1030, Short.MAX_VALUE)
        );
        pGeneralLayout.setVerticalGroup(
            pGeneralLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 510, Short.MAX_VALUE)
        );

        jPanel1.add(pGeneral, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 110, 1030, 510));

        lbl_Logo1.setBackground(new java.awt.Color(204, 204, 204));
        lbl_Logo1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zimagenes/semillaperuanalogo-removebg-preview.png"))); // NOI18N
        jPanel1.add(lbl_Logo1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 200, 90));

        lblBienvenida.setFont(new java.awt.Font("Franklin Gothic Medium", 3, 36)); // NOI18N
        lblBienvenida.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblBienvenida.setText("jLabel1");
        jPanel1.add(lblBienvenida, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 20, 580, 55));

        jP_Bienvenido.setBackground(new java.awt.Color(255, 204, 102));
        jP_Bienvenido.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtCerrarSesion.setBackground(new java.awt.Color(0, 0, 0));
        txtCerrarSesion.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        txtCerrarSesion.setForeground(new java.awt.Color(255, 255, 255));
        txtCerrarSesion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zimagenes_nuevo_registro/icons8-salida-40.png"))); // NOI18N
        txtCerrarSesion.setText("Cerrar Sesion");
        txtCerrarSesion.setBorder(null);
        txtCerrarSesion.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        txtCerrarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtCerrarSesionActionPerformed(evt);
            }
        });
        jP_Bienvenido.add(txtCerrarSesion, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 30, 140, 40));

        jPanel1.add(jP_Bienvenido, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 0, 1030, 110));

        jP_Menu.setBackground(new java.awt.Color(255, 204, 153));
        jP_Menu.setPreferredSize(new java.awt.Dimension(200, 430));
        jP_Menu.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnRegistro.setBackground(new java.awt.Color(255, 204, 153));
        btnRegistro.setFont(new java.awt.Font("Franklin Gothic Medium", 3, 16)); // NOI18N
        btnRegistro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zImagenes_Administrador/users.png"))); // NOI18N
        btnRegistro.setText("Usuarios");
        btnRegistro.setBorder(null);
        btnRegistro.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnRegistro.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistroActionPerformed(evt);
            }
        });
        jP_Menu.add(btnRegistro, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 30, 230, 39));

        btnRegistrodeVentas.setBackground(new java.awt.Color(255, 204, 153));
        btnRegistrodeVentas.setFont(new java.awt.Font("Franklin Gothic Medium", 3, 16)); // NOI18N
        btnRegistrodeVentas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zimagenes/producto.png"))); // NOI18N
        btnRegistrodeVentas.setText("Productos");
        btnRegistrodeVentas.setBorder(null);
        btnRegistrodeVentas.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnRegistrodeVentas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrodeVentasActionPerformed(evt);
            }
        });
        jP_Menu.add(btnRegistrodeVentas, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 90, 230, 40));

        btnFactura1.setBackground(new java.awt.Color(255, 204, 153));
        btnFactura1.setFont(new java.awt.Font("Franklin Gothic Medium", 3, 16)); // NOI18N
        btnFactura1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zImagenes_Administrador/Carrito-de-compras.png"))); // NOI18N
        btnFactura1.setText("Ventas");
        btnFactura1.setBorder(null);
        btnFactura1.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnFactura1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFactura1ActionPerformed(evt);
            }
        });
        jP_Menu.add(btnFactura1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 150, 230, 39));

        btnFactura.setBackground(new java.awt.Color(255, 204, 153));
        btnFactura.setFont(new java.awt.Font("Franklin Gothic Medium", 3, 16)); // NOI18N
        btnFactura.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zImagenes_Administrador/Clientes.png"))); // NOI18N
        btnFactura.setText("Clientes");
        btnFactura.setBorder(null);
        btnFactura.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnFactura.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFacturaActionPerformed(evt);
            }
        });
        jP_Menu.add(btnFactura, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 210, 230, 39));

        jPanel1.add(jP_Menu, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 110, 230, 510));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1261, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void txtCerrarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCerrarSesionActionPerformed
        int rpta = JOptionPane.showOptionDialog(this, "¿Desea volver al inicio de sesion?",
                "Mensaje de confirmacion", JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE, null, null, null);
        if (rpta == JOptionPane.YES_OPTION) {
            dispose(); // Cierra la ventana actual
            FrmLogin frm = new FrmLogin();
            frm.setVisible(true);
        } else if (rpta == JOptionPane.NO_OPTION) {
            System.exit(0);
        } else if (rpta == JOptionPane.CLOSED_OPTION) return;


    }//GEN-LAST:event_txtCerrarSesionActionPerformed

    private void btnRegistroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistroActionPerformed
        PanelEmpleado pr = new PanelEmpleado();
        pr.setVisible(true);

        pGeneral.setLayout(new BorderLayout());
        pGeneral.removeAll();
        pGeneral.add(pr, BorderLayout.CENTER);
        pGeneral.revalidate();
        pGeneral.repaint();
    }//GEN-LAST:event_btnRegistroActionPerformed

    private void btnRegistrodeVentasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrodeVentasActionPerformed
        PanelProducto pr = new PanelProducto();
        pr.setVisible(true);

        pGeneral.setLayout(new BorderLayout());
        pGeneral.removeAll();
        pGeneral.add(pr, BorderLayout.CENTER);
        pGeneral.revalidate();
        pGeneral.repaint();
    }//GEN-LAST:event_btnRegistrodeVentasActionPerformed

    private void btnFacturaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFacturaActionPerformed
        PanelCliente pr = new PanelCliente();
        pr.setVisible(true);

        pGeneral.setLayout(new BorderLayout());
        pGeneral.removeAll();
        pGeneral.add(pr, BorderLayout.CENTER);
        pGeneral.revalidate();
        pGeneral.repaint();
    }//GEN-LAST:event_btnFacturaActionPerformed

    private void btnFactura1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFactura1ActionPerformed
        PanelVenta pr = new PanelVenta();
        pr.setVisible(true);

        pGeneral.setLayout(new BorderLayout());
        pGeneral.removeAll();
        pGeneral.add(pr, BorderLayout.CENTER);
        pGeneral.revalidate();
        pGeneral.repaint();
    }//GEN-LAST:event_btnFactura1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnFactura;
    private javax.swing.JButton btnFactura1;
    private javax.swing.JButton btnRegistro;
    private javax.swing.JButton btnRegistrodeVentas;
    private javax.swing.JPanel jP_Bienvenido;
    private javax.swing.JPanel jP_Menu;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblBienvenida;
    private javax.swing.JLabel lbl_Logo1;
    private javax.swing.JPanel pGeneral;
    private javax.swing.JButton txtCerrarSesion;
    // End of variables declaration//GEN-END:variables

    private void MostrarBienvenida() {
        String nombre = Sesion.empleadoLogueado.getNombre();
        String apellido = Sesion.empleadoLogueado.getApellido();
        lblBienvenida.setText("Bienvenido " + nombre + " " + apellido);
    }
}
