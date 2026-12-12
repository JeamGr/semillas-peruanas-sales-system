package Vista;

import Modelo.Cliente;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import Datos.GestorBDCliente;

public class PanelCliente extends javax.swing.JPanel {

    DefaultTableModel Modelo;
    GestorBDCliente gestorcliente;
    ButtonGroup botonGrupo;
    ButtonGroup botonGrupoDniORuc;
    public PanelCliente() {
        initComponents();
        gestorcliente = new GestorBDCliente();
        String[] NombreColumna = {"id cliente", "nombre / razon social", "dni", "ruc", "direccion", "telefono"};
        Modelo = new DefaultTableModel(NombreColumna, 0);
        tblClientes.setModel(Modelo);

        gestorcliente.actualizarTablaClienteDesdeBD(Modelo);

        btnGuardar.setEnabled(false);
        btnModificar.setEnabled(false);
        btnCancelar.setEnabled(false);

        botonGrupo = new ButtonGroup();
        botonGrupo.add(rbBuscarId);
        botonGrupo.add(rbBuscarNombreRazonSocial);
        botonGrupo.add(rbBuscarDni);
        botonGrupo.add(rbBuscarRuc);

        botonGrupoDniORuc = new ButtonGroup();
        botonGrupoDniORuc.add(rbDni);
        botonGrupoDniORuc.add(rbRuc);

        HabilitarCampos(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPopupMenu1 = new javax.swing.JPopupMenu();
        jMenuItemEliminar = new javax.swing.JMenuItem();
        jMenuItemModificar = new javax.swing.JMenuItem();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        tpClientes = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        rbBuscarId = new javax.swing.JRadioButton();
        rbBuscarNombreRazonSocial = new javax.swing.JRadioButton();
        rbBuscarDni = new javax.swing.JRadioButton();
        rbBuscarRuc = new javax.swing.JRadioButton();
        txtBuscar = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblClientes = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        txtIdCliente = new javax.swing.JTextField();
        txtNombreORazonSocial = new javax.swing.JTextField();
        icono_DNI = new javax.swing.JLabel();
        rbDni = new javax.swing.JRadioButton();
        rbRuc = new javax.swing.JRadioButton();
        txtDniORuc = new javax.swing.JTextField();
        txtDireccion = new javax.swing.JTextField();
        txtTelefono = new javax.swing.JTextField();
        icono_Id = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        icono_Nom = new javax.swing.JLabel();
        titulo_Datos = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        btnNuevo = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();

        jMenuItemEliminar.setText("Eliminar");
        jMenuItemEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemEliminarActionPerformed(evt);
            }
        });
        jPopupMenu1.add(jMenuItemEliminar);

        jMenuItemModificar.setText("Modifcar");
        jMenuItemModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemModificarActionPerformed(evt);
            }
        });
        jPopupMenu1.add(jMenuItemModificar);

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane2.setViewportView(jTextArea1);

        setBackground(new java.awt.Color(227, 254, 227));
        setPreferredSize(new java.awt.Dimension(634, 455));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tpClientes.setBackground(new java.awt.Color(227, 254, 227));

        jPanel1.setBackground(new java.awt.Color(227, 254, 227));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel4.setBackground(new java.awt.Color(227, 254, 227));
        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createTitledBorder(""), "Criterios de Búsqueda", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        rbBuscarId.setBackground(new java.awt.Color(227, 254, 227));
        rbBuscarId.setText("ID");
        rbBuscarId.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel4.add(rbBuscarId, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 50, -1, -1));

        rbBuscarNombreRazonSocial.setBackground(new java.awt.Color(227, 254, 227));
        rbBuscarNombreRazonSocial.setText("Nombre/Razon Social");
        rbBuscarNombreRazonSocial.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel4.add(rbBuscarNombreRazonSocial, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, -1, -1));

        rbBuscarDni.setBackground(new java.awt.Color(227, 254, 227));
        rbBuscarDni.setText("DNI");
        rbBuscarDni.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel4.add(rbBuscarDni, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 130, -1, -1));

        rbBuscarRuc.setBackground(new java.awt.Color(227, 254, 227));
        rbBuscarRuc.setText("RUC");
        rbBuscarRuc.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel4.add(rbBuscarRuc, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 170, -1, -1));
        jPanel4.add(txtBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 210, 210, 30));

        btnBuscar.setBackground(new java.awt.Color(227, 254, 227));
        btnBuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zImagenes_Administrador/consultas.png"))); // NOI18N
        btnBuscar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        jPanel4.add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 270, 95, 69));

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 20, 250, 390));

        jScrollPane1.setBackground(new java.awt.Color(227, 254, 227));

        tblClientes = new javax.swing.JTable(){
            public boolean isCellEditable(int row , int col){
                return false;
            }
        };
        tblClientes.setBackground(new java.awt.Color(227, 254, 227));
        tblClientes.setModel(new javax.swing.table.DefaultTableModel(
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
        tblClientes.setComponentPopupMenu(jPopupMenu1);
        tblClientes.getTableHeader().setResizingAllowed(false);
        tblClientes.getTableHeader().setReorderingAllowed(false);
        tblClientes.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblClientesMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblClientes);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 20, 540, 390));

        tpClientes.addTab("Buscar", jPanel1);

        jPanel2.setBackground(new java.awt.Color(227, 254, 227));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtIdCliente.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED), "Id Cliente:"));
        txtIdCliente.setEnabled(false);
        jPanel2.add(txtIdCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 60, 417, -1));

        txtNombreORazonSocial.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED), "Nombre/Razon Social"));
        jPanel2.add(txtNombreORazonSocial, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 130, 417, -1));

        icono_DNI.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zimagenes_nuevo_registro/icons8-tarjeta-de-identidad-electrónica-50.png"))); // NOI18N
        jPanel2.add(icono_DNI, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 200, -1, 40));

        rbDni.setBackground(new java.awt.Color(227, 254, 227));
        rbDni.setText("DNI");
        rbDni.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel2.add(rbDni, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 210, -1, -1));

        rbRuc.setBackground(new java.awt.Color(227, 254, 227));
        rbRuc.setText("RUC");
        rbRuc.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel2.add(rbRuc, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 210, -1, -1));

        txtDniORuc.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel2.add(txtDniORuc, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 210, 270, 30));

        txtDireccion.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED), "Direccion:"));
        jPanel2.add(txtDireccion, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 270, 417, -1));

        txtTelefono.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED), "Telefono:"));
        jPanel2.add(txtTelefono, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 340, 417, -1));

        icono_Id.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zimagenes_nuevo_registro/icons8-gestión-de-clientes-50.png"))); // NOI18N
        jPanel2.add(icono_Id, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 60, 50, 40));

        jLabel1.setText("jLabel1");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 340, -1, 40));

        icono_Nom.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zimagenes_nuevo_registro/icons8-nombre-75.png"))); // NOI18N
        jPanel2.add(icono_Nom, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 130, -1, 40));

        titulo_Datos.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Datos del Cliente", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N
        jPanel2.add(titulo_Datos, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 20, 570, 400));

        jLabel6.setText("jLabel1");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 270, -1, 40));

        tpClientes.addTab("Nuevo/Modificar", jPanel2);

        add(tpClientes, new org.netbeans.lib.awtextra.AbsoluteConstraints(-4, -4, 900, 490));

        jPanel3.setBackground(new java.awt.Color(227, 254, 227));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createTitledBorder(""), "Mantenimiento", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N
        jPanel3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnNuevo.setBackground(new java.awt.Color(227, 254, 227));
        btnNuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zImagenes_Administrador/nuevo.png"))); // NOI18N
        btnNuevo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });
        jPanel3.add(btnNuevo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, 60, 60));

        btnGuardar.setBackground(new java.awt.Color(227, 254, 227));
        btnGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zImagenes_RegisVenta/guardar.png"))); // NOI18N
        btnGuardar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        jPanel3.add(btnGuardar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 130, 60, 60));

        btnModificar.setBackground(new java.awt.Color(227, 254, 227));
        btnModificar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zImagenes_Administrador/edit.png"))); // NOI18N
        btnModificar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });
        jPanel3.add(btnModificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 240, 60, 60));

        btnCancelar.setBackground(new java.awt.Color(227, 254, 227));
        btnCancelar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zimagenes/icons8-eliminar-25.png"))); // NOI18N
        btnCancelar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        jPanel3.add(btnCancelar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 350, 60, 60));

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Cancelar");
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 410, 60, -1));

        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Nuevo");
        jPanel3.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 90, 60, -1));

        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Guardar");
        jPanel3.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 190, 60, -1));

        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Modificar");
        jPanel3.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 300, 60, -1));

        add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 20, 120, 440));
    }// </editor-fold>//GEN-END:initComponents

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed

        LimpiarCampos();
        HabilitarCampos(true);
        tpClientes.setSelectedIndex(1);
        tblClientes.setEnabled(false);

        ActivarBotones("nuevo");
        txtNombreORazonSocial.requestFocus();
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        if (!ValidarCampos()) {
            return;
        }
        if (gestorcliente.existeCliente(txtNombreORazonSocial.getText(), txtDniORuc.getText())) {
            JOptionPane.showMessageDialog(null, "El cliente ya existe.");
            return;
        }
        Cliente cliente = CrearClienteDesdeFormulario();
        if (cliente == null) {
            JOptionPane.showMessageDialog(this, "No se pudo guardar el Cliente");
            return;
        }
        if (!gestorcliente.GuardarCliente(cliente)) {
            return;
        }
        tpClientes.setSelectedIndex(0);
        gestorcliente.actualizarTablaClienteDesdeBD(Modelo);
        LimpiarCampos();
        HabilitarCampos(false);
        tblClientes.setEnabled(true);
        ActivarBotones("guardar");
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed

        if (!ValidarCampos()) {
            btnModificar.setEnabled(true);
            return;
        }
        if (gestorcliente.existeClienteAlEditar(txtNombreORazonSocial.getText(),
                txtDniORuc.getText(), Integer.parseInt(txtIdCliente.getText()))) {
            JOptionPane.showMessageDialog(null, "El cliente ya existe.");
            return;
        }
        Cliente cliente = CrearClienteDesdeFormulario();
        if (cliente == null) {
            JOptionPane.showMessageDialog(this, "No se pudo guardar el Cliente");
            return;
        }
        
        gestorcliente.ActualizarCliente(cliente);
        gestorcliente.actualizarTablaClienteDesdeBD(Modelo);
        tblClientes.setEnabled(true);
        tpClientes.setSelectedIndex(0);
        ActivarBotones("modificar");
        LimpiarCampos();
        HabilitarCampos(false);
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        tblClientes.setEnabled(true);
        tpClientes.setSelectedIndex(0);
        tblClientes.setEnabled(true);
        botonGrupo.clearSelection();
        botonGrupoDniORuc.clearSelection();

        ActivarBotones("cancelar");

        gestorcliente.actualizarTablaClienteDesdeBD(Modelo);
        LimpiarCampos();
        HabilitarCampos(false);
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        String Buscar = txtBuscar.getText().trim();

        if (botonGrupo.getSelection()==null) {
            JOptionPane.showMessageDialog(this, "Seleccionar una casilla");
            return;
        }

        if (Buscar.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Rellenar el cuadro de texto de búsqueda");
            return;
        }

        String columna = "";
        if (rbBuscarId.isSelected()) {
            columna = "id_cliente";
        } else if (rbBuscarNombreRazonSocial.isSelected()) {
            columna = "nombre_razonsocial";
        } else if (rbBuscarDni.isSelected()) {
            columna = "dni";
        } else if (rbBuscarRuc.isSelected()) {
            columna = "ruc";
        }

        if (!gestorcliente.verificarClienteEnBD(Buscar, columna)) {
            JOptionPane.showMessageDialog(null, "No se encontró el cliente");
            return;
        }

        gestorcliente.mostrarBusquedaTablaClienteDesdeBD(Modelo, Buscar, columna);
        ActivarBotones("buscar");
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void jMenuItemEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemEliminarActionPerformed

        if (txtIdCliente.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Selecciona un Cliente");
            return;
        }
        int fila = tblClientes.getSelectedRow();
        String nombreCliente = tblClientes.getValueAt(fila, 1).toString();
        int rpta = JOptionPane.showOptionDialog(this, "¿Esta seguro de eliminar a " + nombreCliente + "?",
                "Mensaje de confirmacion", JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE, null, null, null);
        if (rpta == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(txtIdCliente.getText());
            gestorcliente.EliminarClientePorId(id);
            gestorcliente.actualizarTablaClienteDesdeBD(Modelo);
            LimpiarCampos();
        }

    }//GEN-LAST:event_jMenuItemEliminarActionPerformed

    private void tblClientesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblClientesMouseClicked
        if (!tblClientes.isEnabled()) {
            return;
        }
        if (evt.getClickCount() == 1) {
            MostrarClienteSeleccionado();
        }
    }//GEN-LAST:event_tblClientesMouseClicked

    private void jMenuItemModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemModificarActionPerformed
        HabilitarCampos(true);
        if (txtIdCliente.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Selecciona un usuario");
            return;
        }
        tblClientes.setEnabled(false);
        ActivarBotones("menuItemModifcar");
        txtNombreORazonSocial.requestFocus();
        tpClientes.setSelectedIndex(1);
    }//GEN-LAST:event_jMenuItemModificarActionPerformed

    //Metodos Adiccionales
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

    public void HabilitarCampos(boolean habilitar) {

        txtNombreORazonSocial.setEnabled(habilitar);
        txtDniORuc.setEnabled(habilitar);
        txtDireccion.setEnabled(habilitar);
        txtTelefono.setEnabled(habilitar);
        rbDni.setEnabled(habilitar);
        rbRuc.setEnabled(habilitar);
    }

    public boolean ValidarCampos() {

        if (txtNombreORazonSocial.getText().trim().isEmpty() || txtDniORuc.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nombre/Razón Social o DNI/RUC están vacíos.");
            return false;
        }

        if (!rbDni.isSelected() && !rbRuc.isSelected()) {
            JOptionPane.showMessageDialog(null, "Seleccione DNI o RUC.");
            return false;
        }

        if (rbDni.isSelected() && txtDniORuc.getText().trim().length() != 8) {
            JOptionPane.showMessageDialog(null, "Ingrese un DNI válido.");
            return false;
        }

        if (rbRuc.isSelected() && txtDniORuc.getText().trim().length() != 11) {
            JOptionPane.showMessageDialog(null, "Ingrese un RUC válido.");
            return false;
        }
        if(txtDireccion.getText().trim().isEmpty()){
            JOptionPane.showMessageDialog(this,"Ingrese una direccion");
            return false;
        }
        if(txtTelefono.getText().trim().isEmpty()){
            JOptionPane.showMessageDialog(this,"Ingrese un telefono");
            return false;
        }
        return true;
    }

    public Cliente CrearClienteDesdeFormulario() {
        Cliente cliente = new Cliente();

        if (!txtIdCliente.getText().trim().isEmpty()) {
            cliente.setId_cliente(Integer.parseInt(txtIdCliente.getText()));
        }

        cliente.setNombreRazonSocial(txtNombreORazonSocial.getText());
        cliente.setDireccion(txtDireccion.getText().isEmpty() ? "-----------" : txtDireccion.getText());
        cliente.setTelefono(txtTelefono.getText().isEmpty() ? "-----------" : txtTelefono.getText());

        if (rbDni.isSelected()) {
            cliente.setDni(txtDniORuc.getText());
            cliente.setRuc("-----------");
        } else {
            cliente.setDni("--------");
            cliente.setRuc(txtDniORuc.getText());
        }

        return cliente;
    }

    public void MostrarClienteSeleccionado() {

        int fila = tblClientes.getSelectedRow();
        String DNI_VACIO = "--------";
        String RUC_VACIO = "-----------";

        txtIdCliente.setText(tblClientes.getValueAt(fila, 0).toString());

        txtNombreORazonSocial.setText(tblClientes.getValueAt(fila, 1).toString());

        String dni = tblClientes.getValueAt(fila, 2).toString();
        String ruc = tblClientes.getValueAt(fila, 3).toString();

        if (!DNI_VACIO.equals(dni)) {
            rbDni.setSelected(true);
            txtDniORuc.setText(dni);
        } else if (!RUC_VACIO.equals(ruc)) {
            rbRuc.setSelected(true);
            txtDniORuc.setText(ruc);
        }

        txtDireccion.setText(tblClientes.getValueAt(fila, 4).toString());

        txtTelefono.setText(tblClientes.getValueAt(fila, 5).toString());
    }

    public void LimpiarCampos() {
        txtIdCliente.setText("");
        txtNombreORazonSocial.setText("");
        txtDniORuc.setText("");
        txtDireccion.setText("");
        txtTelefono.setText("");
        txtBuscar.setText("");
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JLabel icono_DNI;
    private javax.swing.JLabel icono_Id;
    private javax.swing.JLabel icono_Nom;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JMenuItem jMenuItemEliminar;
    private javax.swing.JMenuItem jMenuItemModificar;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JRadioButton rbBuscarDni;
    private javax.swing.JRadioButton rbBuscarId;
    private javax.swing.JRadioButton rbBuscarNombreRazonSocial;
    private javax.swing.JRadioButton rbBuscarRuc;
    private javax.swing.JRadioButton rbDni;
    private javax.swing.JRadioButton rbRuc;
    private javax.swing.JTable tblClientes;
    private javax.swing.JLabel titulo_Datos;
    private javax.swing.JTabbedPane tpClientes;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.JTextField txtDireccion;
    private javax.swing.JTextField txtDniORuc;
    private javax.swing.JTextField txtIdCliente;
    private javax.swing.JTextField txtNombreORazonSocial;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables

}
