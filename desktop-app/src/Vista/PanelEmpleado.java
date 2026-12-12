package Vista;

import Modelo.Empleado;
import Datos.GestorBDEmpleado;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;

public class PanelEmpleado extends javax.swing.JPanel {

    DefaultTableModel Modelo;
    GestorBDEmpleado gestorEmpleado;
    ButtonGroup botonGrupo;
    public PanelEmpleado() {
        initComponents();

        gestorEmpleado = new GestorBDEmpleado();
        String[] NombreColumna = {"id", "nombre", "apellido", "nombre de usuario", "clave", "rol"};

        Modelo = new DefaultTableModel(NombreColumna, 0);

        tblEmpleado.setModel(Modelo);

        gestorEmpleado.actualizarTablaDesdeBD(Modelo);
        ActivarBotones("inicio");
        botonGrupo = new ButtonGroup();
        botonGrupo.add(rbIdEmpleado);
        botonGrupo.add(rbNombre);
        botonGrupo.add(rbApellido);
        botonGrupo.add(rbNombreUsuario);
        botonGrupo.add(rbRol);
        habilitarCampos(false);
        UIManager.put("OptionPane.yesButtonText", "Sí");
        UIManager.put("OptionPane.noButtonText", "No");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPopupMenu1 = new javax.swing.JPopupMenu();
        jMenuItemEliminar = new javax.swing.JMenuItem();
        jMenuItemModificar = new javax.swing.JMenuItem();
        tpEmpleado = new javax.swing.JTabbedPane();
        jPanel3 = new javax.swing.JPanel();
        jpBuscar = new javax.swing.JPanel();
        rbIdEmpleado = new javax.swing.JRadioButton();
        rbNombre = new javax.swing.JRadioButton();
        rbApellido = new javax.swing.JRadioButton();
        rbNombreUsuario = new javax.swing.JRadioButton();
        rbRol = new javax.swing.JRadioButton();
        txtBuscar = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblEmpleado = new javax.swing.JTable();
        jpNuevoModificar = new javax.swing.JPanel();
        txtIdEmpleado = new javax.swing.JTextField();
        txtNombre = new javax.swing.JTextField();
        txtApellido = new javax.swing.JTextField();
        txtNombreUsuario = new javax.swing.JTextField();
        txtClave = new javax.swing.JTextField();
        cbRol = new javax.swing.JComboBox<>();
        lnl_lo_ape = new javax.swing.JLabel();
        lbl_lo_nom = new javax.swing.JLabel();
        lbl_Tit_Datos = new javax.swing.JLabel();
        lnl_lo_ape1 = new javax.swing.JLabel();
        lnl_lo_ape2 = new javax.swing.JLabel();
        lnl_lo_ape3 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        btnCancelar = new javax.swing.JButton();
        btnNuevo = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        jMenuItemEliminar.setText("Eliminar");
        jMenuItemEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemEliminarActionPerformed(evt);
            }
        });
        jPopupMenu1.add(jMenuItemEliminar);

        jMenuItemModificar.setText("Modificar");
        jMenuItemModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemModificarActionPerformed(evt);
            }
        });
        jPopupMenu1.add(jMenuItemModificar);

        setBackground(new java.awt.Color(255, 255, 204));
        setToolTipText("");
        setPreferredSize(new java.awt.Dimension(634, 455));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tpEmpleado.setBackground(new java.awt.Color(255, 255, 204));
        tpEmpleado.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));

        jPanel3.setBackground(new java.awt.Color(255, 255, 204));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jpBuscar.setBackground(new java.awt.Color(255, 255, 204));
        jpBuscar.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Criterios de Busqueda:", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N
        jpBuscar.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        rbIdEmpleado.setBackground(new java.awt.Color(255, 255, 204));
        rbIdEmpleado.setText("ID Empleado");
        rbIdEmpleado.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jpBuscar.add(rbIdEmpleado, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 40, -1, -1));

        rbNombre.setBackground(new java.awt.Color(255, 255, 204));
        rbNombre.setText("Nombre");
        rbNombre.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jpBuscar.add(rbNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 80, -1, -1));

        rbApellido.setBackground(new java.awt.Color(255, 255, 204));
        rbApellido.setText("Apellido");
        rbApellido.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jpBuscar.add(rbApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 120, -1, -1));

        rbNombreUsuario.setBackground(new java.awt.Color(255, 255, 204));
        rbNombreUsuario.setText("Nombre de Usuario");
        rbNombreUsuario.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jpBuscar.add(rbNombreUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 160, -1, -1));

        rbRol.setBackground(new java.awt.Color(255, 255, 204));
        rbRol.setText("Rol");
        rbRol.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jpBuscar.add(rbRol, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 200, -1, -1));
        jpBuscar.add(txtBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 260, 200, 30));

        btnBuscar.setBackground(new java.awt.Color(255, 255, 204));
        btnBuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zImagenes_Administrador/consultas.png"))); // NOI18N
        btnBuscar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        jpBuscar.add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 320, 110, 70));

        jPanel3.add(jpBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 260, 430));

        tblEmpleado = new javax.swing.JTable(){
            public boolean isCellEditable(int row, int col){
                return false;
            }
        };
        tblEmpleado.setBackground(new java.awt.Color(255, 255, 204));
        tblEmpleado.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tblEmpleado.setComponentPopupMenu(jPopupMenu1);
        tblEmpleado.getTableHeader().setResizingAllowed(false);
        tblEmpleado.getTableHeader().setReorderingAllowed(false);
        tblEmpleado.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblEmpleadoMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblEmpleado);

        jPanel3.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 20, 580, 420));

        tpEmpleado.addTab("Buscar", jPanel3);

        jpNuevoModificar.setBackground(new java.awt.Color(255, 255, 204));
        jpNuevoModificar.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtIdEmpleado.setEditable(false);
        txtIdEmpleado.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED), "ID Empleado:"));
        jpNuevoModificar.add(txtIdEmpleado, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 60, 233, -1));

        txtNombre.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED), "Nombre:"));
        jpNuevoModificar.add(txtNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 120, 233, -1));

        txtApellido.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED), "Apellido:"));
        jpNuevoModificar.add(txtApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 180, 233, -1));

        txtNombreUsuario.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED), "Nombre de Usuario:"));
        jpNuevoModificar.add(txtNombreUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 240, 233, -1));

        txtClave.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED), "Clave:"));
        jpNuevoModificar.add(txtClave, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 300, 233, -1));

        cbRol.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "----Seleccionar----", "Administrador", "Vendedor" }));
        cbRol.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED), "Rol:"));
        jpNuevoModificar.add(cbRol, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 360, 233, -1));

        lnl_lo_ape.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zimagenes_nuevo_registro/icons8-gestión-de-clientes-50.png"))); // NOI18N
        jpNuevoModificar.add(lnl_lo_ape, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 60, -1, 40));

        lbl_lo_nom.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zimagenes_nuevo_registro/icons8-nombre-50.png"))); // NOI18N
        jpNuevoModificar.add(lbl_lo_nom, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 110, 50, 60));

        lbl_Tit_Datos.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Datos del Usuario", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N
        jpNuevoModificar.add(lbl_Tit_Datos, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 20, 350, 430));

        lnl_lo_ape1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zimagenes_nuevo_registro/icons8-nombre-50.png"))); // NOI18N
        jpNuevoModificar.add(lnl_lo_ape1, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 170, 50, 60));

        lnl_lo_ape2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zImagenes_Administrador/users.png"))); // NOI18N
        jpNuevoModificar.add(lnl_lo_ape2, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 240, -1, 40));

        lnl_lo_ape3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zimagenes_nuevo_registro/icons8-contraseña-30 (1).png"))); // NOI18N
        jpNuevoModificar.add(lnl_lo_ape3, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 300, -1, 40));

        tpEmpleado.addTab("Nuevo/Modificar", jpNuevoModificar);

        add(tpEmpleado, new org.netbeans.lib.awtextra.AbsoluteConstraints(-4, -4, 880, 500));
        tpEmpleado.getAccessibleContext().setAccessibleDescription("");

        jPanel1.setBackground(new java.awt.Color(255, 255, 204));
        jPanel1.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Mantenimiento:", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnCancelar.setBackground(new java.awt.Color(255, 255, 204));
        btnCancelar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zimagenes/icons8-eliminar-25.png"))); // NOI18N
        btnCancelar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        jPanel1.add(btnCancelar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 330, 60, 60));

        btnNuevo.setBackground(new java.awt.Color(255, 255, 204));
        btnNuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zImagenes_Administrador/nuevo.png"))); // NOI18N
        btnNuevo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });
        jPanel1.add(btnNuevo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, 60, 60));

        btnGuardar.setBackground(new java.awt.Color(255, 255, 204));
        btnGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zImagenes_RegisVenta/guardar.png"))); // NOI18N
        btnGuardar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        jPanel1.add(btnGuardar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 130, 60, 60));

        btnModificar.setBackground(new java.awt.Color(255, 255, 204));
        btnModificar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zImagenes_Administrador/edit.png"))); // NOI18N
        btnModificar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });
        jPanel1.add(btnModificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 230, 60, 60));

        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Nuevo");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 60, -1));

        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Guardar");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 190, 60, -1));

        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Modificar");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 290, 60, -1));

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Cancelar");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 390, 60, -1));

        add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 30, 120, 440));

        getAccessibleContext().setAccessibleName("");
    }// </editor-fold>//GEN-END:initComponents

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        String Buscar = txtBuscar.getText().trim();
        String nombreColumna = "";
        if (botonGrupo.getSelection() == null) {
            JOptionPane.showMessageDialog(this, "Selecionar una casilla");
            return;
        }
        if (Buscar.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Rellenar el cuadro de texto de busqueda");
            return;
        }
        if (rbIdEmpleado.isSelected()) {
            nombreColumna = "id_empleado";
        }
        if (rbNombre.isSelected()) {
            nombreColumna = "nombre";
        }
        if (rbApellido.isSelected()) {
            nombreColumna = "apellido";
        }
        if (rbNombreUsuario.isSelected()) {
            nombreColumna = "nombre_usuario";
        }
        if (rbRol.isSelected()) {

            nombreColumna = "rol";
        }
        if (!gestorEmpleado.existeEmpleadoEnBD(Buscar, nombreColumna)) {
            JOptionPane.showMessageDialog(this, "No se encontro el empleado");
            ActivarBotones("buscar");
            return;
        }
        gestorEmpleado.MostrarBusquedaEmpleado(Modelo, Buscar, nombreColumna);
        ActivarBotones("buscar");
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        tpEmpleado.setSelectedIndex(1);
        habilitarCampos(true);
        LimpiarCampos();
        tblEmpleado.setEnabled(false);
        ActivarBotones("nuevo");
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        if (!ValidarCampos()) {
            return;
        }
        String nombreUsuario = txtNombreUsuario.getText().trim();
        if (gestorEmpleado.existeEmpleadoEnBD(nombreUsuario, "nombre_usuario")) {
            JOptionPane.showMessageDialog(this, "El empleado ya existe");
            return;
        }
        Empleado empleado = CrearEmpleadoDesdeFormulario();
        if (empleado == null) {
            JOptionPane.showMessageDialog(this, "Error inesperado verifique si todas las casillas estan rellenas");
            return;
        }
        if (!gestorEmpleado.guardarEmpleadoBD(empleado)) {
            JOptionPane.showMessageDialog(this, "Error al registrar empleado. Consulte al administrador.");
            return;
        }
        tblEmpleado.setEnabled(true);
        tpEmpleado.setSelectedIndex(0);
        LimpiarCampos();
        gestorEmpleado.actualizarTablaDesdeBD(Modelo);
        JOptionPane.showMessageDialog(this, "Datos Guardados");
        ActivarBotones("guardar");

    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        if (!ValidarCampos()) {
            return;
        }

        String nombreUsuario = txtNombreUsuario.getText().trim();
        int idEmpleado = 0;
        try {
            idEmpleado = Integer.parseInt(txtIdEmpleado.getText().trim());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Seleccione el empleado");
        }

        if (gestorEmpleado.existeEmpleadoEnBDAlEditar(nombreUsuario, "nombre_usuario", idEmpleado)) {
            JOptionPane.showMessageDialog(this, "El empleado ya existe");
            return;
        }
        Empleado empleado = CrearEmpleadoDesdeFormulario();
        if (empleado == null) {
            JOptionPane.showMessageDialog(this, "Error inesperado verifique si todas las casillas estan rellenas");
            return;
        }
        if (!gestorEmpleado.actualizarEmpleado(empleado)) {
            JOptionPane.showMessageDialog(this, "Error al registrar empleado. Consulte al administrador.");
            return;
        }
        tblEmpleado.setEnabled(true);
        LimpiarCampos();
        habilitarCampos(false);
        gestorEmpleado.actualizarTablaDesdeBD(Modelo);
        tpEmpleado.setSelectedIndex(0);
        ActivarBotones("modificar");
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        tblEmpleado.setEnabled(true);
        tpEmpleado.setSelectedIndex(0);

        botonGrupo.clearSelection();

        ActivarBotones("cancelar");

        gestorEmpleado.actualizarTablaDesdeBD(Modelo);
        LimpiarCampos();
        habilitarCampos(false);
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void jMenuItemEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemEliminarActionPerformed
        if (txtIdEmpleado.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona un empleado");
            return;
        }
        int fila = tblEmpleado.getSelectedRow();
        String nombreEmpleado = tblEmpleado.getValueAt(fila, 1).toString();
        int rpta = JOptionPane.showOptionDialog(this, "¿Esta seguro de eliminar " + nombreEmpleado + "?",
                "Mensaje de confirmacion", JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE, null, null, null);

        if (rpta == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(txtIdEmpleado.getText());

            gestorEmpleado.eliminarEmpleadoConId(id);
            gestorEmpleado.actualizarTablaDesdeBD(Modelo);
            LimpiarCampos();
        }
    }//GEN-LAST:event_jMenuItemEliminarActionPerformed

    private void jMenuItemModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemModificarActionPerformed
        habilitarCampos(true);

        if (txtIdEmpleado.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecciona un usuario");
            return;
        }
        tblEmpleado.setEnabled(false);
        ActivarBotones("menuItemModifcar");
        txtNombre.requestFocus();
        tpEmpleado.setSelectedIndex(1);
    }//GEN-LAST:event_jMenuItemModificarActionPerformed

    private void tblEmpleadoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblEmpleadoMouseClicked
        if (!tblEmpleado.isEnabled()) {
            return;
        }
        MostrarProductoSeleccionado();

    }//GEN-LAST:event_tblEmpleadoMouseClicked

    //METODOS ADICIONALES
    public void ActivarBotones(String nombreBoton) {
        if ("nuevo".equals(nombreBoton)) {
            btnNuevo.setEnabled(false);
            btnGuardar.setEnabled(true);
            btnModificar.setEnabled(false);
            btnCancelar.setEnabled(true);
            btnBuscar.setEnabled(false);
        } else if ("guardar".equals(nombreBoton) || "modificar".equals(nombreBoton) || "cancelar".equals(nombreBoton) || "inicio".equals(nombreBoton)) {
            btnNuevo.setEnabled(true);
            btnGuardar.setEnabled(false);
            btnModificar.setEnabled(false);
            btnCancelar.setEnabled(false);
            btnBuscar.setEnabled(true);
        } else if ("buscar".equals(nombreBoton)) {
            btnNuevo.setEnabled(false);
            btnGuardar.setEnabled(false);
            btnModificar.setEnabled(false);
            btnCancelar.setEnabled(true);
            btnBuscar.setEnabled(true);
        } else if ("menuItemModifcar".equals(nombreBoton)) {
            btnNuevo.setEnabled(false);
            btnGuardar.setEnabled(false);
            btnModificar.setEnabled(true);
            btnCancelar.setEnabled(true);
            btnBuscar.setEnabled(false);
        }

    }

    public void habilitarCampos(boolean habilitar) {
        txtNombre.setEnabled(habilitar);
        txtApellido.setEnabled(habilitar);
        txtNombreUsuario.setEnabled(habilitar);
        txtClave.setEnabled(habilitar);
        cbRol.setEnabled(habilitar);
    }

    public boolean ValidarCampos() {
        if (txtNombre.getText().trim().isEmpty()
                || txtApellido.getText().trim().isEmpty()
                || txtNombreUsuario.getText().trim().isEmpty()
                || txtClave.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor, completa todos los campos.");
            return false;
        }
        if (cbRol.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(this, "Selecciona una presentación.");
            return false;
        }
        return true;
    }

    public void LimpiarCampos() {
        txtNombre.setText("");
        txtApellido.setText("");
        txtNombreUsuario.setText("");
        txtClave.setText("");
        txtBuscar.setText("");
        cbRol.setSelectedIndex(0);
    }

    public Empleado CrearEmpleadoDesdeFormulario() {

        Empleado empleado = new Empleado();

        if (!txtIdEmpleado.getText().trim().isEmpty()) {
            int idEmpleado = Integer.parseInt(txtIdEmpleado.getText());
            empleado.setId(idEmpleado);
        }
        empleado.setNombre(txtNombre.getText());
        empleado.setApellido(txtApellido.getText());
        empleado.setUsuario(txtNombreUsuario.getText());
        empleado.setClave(txtClave.getText());
        empleado.setRol(cbRol.getSelectedItem().toString());

        return empleado;
    }

    public void MostrarProductoSeleccionado() {
        int fila = tblEmpleado.getSelectedRow();

        txtIdEmpleado.setText(tblEmpleado.getValueAt(fila, 0).toString());
        txtNombre.setText(tblEmpleado.getValueAt(fila, 1).toString());
        txtApellido.setText(tblEmpleado.getValueAt(fila, 2).toString());
        txtNombreUsuario.setText(tblEmpleado.getValueAt(fila, 3).toString());
        txtClave.setText(tblEmpleado.getValueAt(fila, 4).toString());

        if ("Administrador".equals(tblEmpleado.getValueAt(fila, 5).toString())) {
            cbRol.setSelectedIndex(1);
        } else if ("Vendedor".equals(tblEmpleado.getValueAt(fila, 5).toString())) {
            cbRol.setSelectedIndex(2);
        }
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JComboBox<String> cbRol;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JMenuItem jMenuItemEliminar;
    private javax.swing.JMenuItem jMenuItemModificar;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel jpBuscar;
    private javax.swing.JPanel jpNuevoModificar;
    private javax.swing.JLabel lbl_Tit_Datos;
    private javax.swing.JLabel lbl_lo_nom;
    private javax.swing.JLabel lnl_lo_ape;
    private javax.swing.JLabel lnl_lo_ape1;
    private javax.swing.JLabel lnl_lo_ape2;
    private javax.swing.JLabel lnl_lo_ape3;
    private javax.swing.JRadioButton rbApellido;
    private javax.swing.JRadioButton rbIdEmpleado;
    private javax.swing.JRadioButton rbNombre;
    private javax.swing.JRadioButton rbNombreUsuario;
    private javax.swing.JRadioButton rbRol;
    private javax.swing.JTable tblEmpleado;
    private javax.swing.JTabbedPane tpEmpleado;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.JTextField txtClave;
    private javax.swing.JTextField txtIdEmpleado;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtNombreUsuario;
    // End of variables declaration//GEN-END:variables

}
