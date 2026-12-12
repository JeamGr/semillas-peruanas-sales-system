package Vista;

import Modelo.Cliente;
import Modelo.DetalleVenta;
import Modelo.Producto;
import Modelo.Venta;
import Datos.GestorBDCliente;
import Datos.GestorBDProducto;
import Datos.GestorBDVenta;
import Logica.ControladorVenta;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.swing.ButtonGroup;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import javax.swing.table.DefaultTableModel;

public class PanelVenta extends javax.swing.JPanel {

    DefaultTableModel modeloTblVenta;
    DefaultTableModel modelotblRegistroVenta;
    private boolean cargandoProductos = false;
    GestorBDVenta gestorVenta;
    GestorBDProducto gestorProducto;
    GestorBDCliente gestorCliente;
    ControladorVenta controladorVenta;
    ButtonGroup botonGrupo;
    List<Producto> listaProducto;
    List<Cliente> listaCliente;

    public PanelVenta() {
        initComponents();
        gestorVenta = new GestorBDVenta();
        gestorProducto = new GestorBDProducto();
        gestorCliente = new GestorBDCliente();
        controladorVenta = new ControladorVenta();

        String[] NombreColumnaTblVenta = {"id venta", "fecha", "cliente", "total"};
        String[] NombreColumnaTblRegistroVenta = {"ID detalleVenta ", "ID Producto", "ID Presentacion", "Producto", "Presentacion", "cantidad", "precio unitario", "Subtotal"};

        modeloTblVenta = new DefaultTableModel(NombreColumnaTblVenta, 0);
        modelotblRegistroVenta = new DefaultTableModel(NombreColumnaTblRegistroVenta, 0);

        tblVenta.setModel(modeloTblVenta);
        tblRegistroVenta.setModel(modelotblRegistroVenta);

        //Este for ayuda a q los id del detalle de la venta , del producto y de 
        //la presentacion se esconda porque el usuario no tiene porque ver eso
        for (int i = 0; i < 3; i++) {
            tblRegistroVenta.getColumnModel().getColumn(i).setMinWidth(0);
            tblRegistroVenta.getColumnModel().getColumn(i).setMaxWidth(0);
            tblRegistroVenta.getColumnModel().getColumn(i).setWidth(0);
        }

        gestorVenta.ActualizarTablaVenta(modeloTblVenta);
        ActivarBotones("inicio");

        botonGrupo = new ButtonGroup();
        botonGrupo.add(rbIdVenta);
        botonGrupo.add(rbFecha);
        botonGrupo.add(rbNombreCliente);

        cargarProductos();
        cargarClientes();

        habilitarCampos(false);
        btnImprimir.setEnabled(false);
        btnGuardarModificacion.setVisible(false);
        lblGuardarModificacion.setVisible(false);
        UIManager.put("OptionPane.yesButtonText", "Sí");
        UIManager.put("OptionPane.noButtonText", "No");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPopupMenuParatblVenta = new javax.swing.JPopupMenu();
        jMenuItemModificarTblVentas = new javax.swing.JMenuItem();
        jMenuItemVerDetalle = new javax.swing.JMenuItem();
        jMenuItemEliminar = new javax.swing.JMenuItem();
        jMenuItemGenerarPDF = new javax.swing.JMenuItem();
        jPopupMenuParaTblRegistrarVenta = new javax.swing.JPopupMenu();
        jMenuItemModificarDetalle = new javax.swing.JMenuItem();
        jMenuItemEliminartblRegistroVentas = new javax.swing.JMenuItem();
        tpVentas = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        rbIdVenta = new javax.swing.JRadioButton();
        rbFecha = new javax.swing.JRadioButton();
        rbNombreCliente = new javax.swing.JRadioButton();
        txtBuscar = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblVenta = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        txtIdVenta = new javax.swing.JTextField();
        txtFecha = new javax.swing.JTextField();
        cbCliente = new javax.swing.JComboBox<>();
        cbProducto = new javax.swing.JComboBox<>();
        txtCantidad = new javax.swing.JTextField();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblRegistroVenta = new javax.swing.JTable();
        txtPrecio = new javax.swing.JTextField();
        txtTotal = new javax.swing.JTextField();
        btnGuardarModificacion = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        lblGuardarModificacion = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jLabel12 = new javax.swing.JLabel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        btnInsertar = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        btnImprimir = new javax.swing.JButton();
        btnGuardar = new javax.swing.JButton();
        btnModificar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();
        jLabel16 = new javax.swing.JLabel();
        btnNuevo = new javax.swing.JButton();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        lblCancelar = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();

        jMenuItemModificarTblVentas.setText("Modificar");
        jMenuItemModificarTblVentas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemModificarTblVentasActionPerformed(evt);
            }
        });
        jPopupMenuParatblVenta.add(jMenuItemModificarTblVentas);

        jMenuItemVerDetalle.setText("Ver Detalle");
        jMenuItemVerDetalle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemVerDetalleActionPerformed(evt);
            }
        });
        jPopupMenuParatblVenta.add(jMenuItemVerDetalle);

        jMenuItemEliminar.setText("Eliminar");
        jMenuItemEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemEliminarActionPerformed(evt);
            }
        });
        jPopupMenuParatblVenta.add(jMenuItemEliminar);

        jMenuItemGenerarPDF.setText("Generar PDF");
        jMenuItemGenerarPDF.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemGenerarPDFActionPerformed(evt);
            }
        });
        jPopupMenuParatblVenta.add(jMenuItemGenerarPDF);

        jMenuItemModificarDetalle.setText("Modificar");
        jMenuItemModificarDetalle.setComponentPopupMenu(jPopupMenuParaTblRegistrarVenta);
        jMenuItemModificarDetalle.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemModificarDetalleActionPerformed(evt);
            }
        });
        jPopupMenuParaTblRegistrarVenta.add(jMenuItemModificarDetalle);

        jMenuItemEliminartblRegistroVentas.setText("Eliminar");
        jMenuItemEliminartblRegistroVentas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItemEliminartblRegistroVentasActionPerformed(evt);
            }
        });
        jPopupMenuParaTblRegistrarVenta.add(jMenuItemEliminartblRegistroVentas);

        setBackground(new java.awt.Color(187, 230, 230));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tpVentas.setBackground(new java.awt.Color(187, 230, 230));

        jPanel1.setBackground(new java.awt.Color(187, 230, 230));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel4.setBackground(new java.awt.Color(187, 230, 230));
        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Criterios de Busqueda", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        rbIdVenta.setText("Id venta");
        rbIdVenta.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel4.add(rbIdVenta, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 40, -1, -1));

        rbFecha.setText("Fecha");
        rbFecha.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel4.add(rbFecha, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 80, -1, -1));

        rbNombreCliente.setText("Nombre Cliente");
        rbNombreCliente.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        jPanel4.add(rbNombreCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 120, -1, -1));
        jPanel4.add(txtBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 70, 331, 30));

        btnBuscar.setBackground(new java.awt.Color(187, 230, 230));
        btnBuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zImagenes_Administrador/consultas.png"))); // NOI18N
        btnBuscar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });
        jPanel4.add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(570, 50, 60, 60));

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 20, 670, 150));

        tblVenta = new javax.swing.JTable(){
            public boolean isCellEditable(int row, int col){
                return false;
            }
        };
        tblVenta.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tblVenta.setComponentPopupMenu(jPopupMenuParatblVenta);
        tblVenta.getTableHeader().setResizingAllowed(false);
        tblVenta.getTableHeader().setReorderingAllowed(false);
        tblVenta.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblVentaMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblVenta);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 180, 810, 270));

        tpVentas.addTab("Buscar", jPanel1);

        jPanel2.setBackground(new java.awt.Color(187, 230, 230));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtIdVenta.setEditable(false);
        txtIdVenta.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel2.add(txtIdVenta, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 30, 105, 30));

        txtFecha.setEditable(false);
        txtFecha.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel2.add(txtFecha, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 40, 179, 30));

        cbCliente.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        cbCliente.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel2.add(cbCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 30, 280, 30));

        cbProducto.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        cbProducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbProductoActionPerformed(evt);
            }
        });
        jPanel2.add(cbProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 120, 217, 30));

        txtCantidad.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel2.add(txtCantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 170, 220, 30));

        tblRegistroVenta= new javax.swing.JTable(){
            public boolean isCellEditable(int row, int col){
                return false;
            }
        };
        tblRegistroVenta.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {},
                {},
                {},
                {}
            },
            new String [] {

            }
        ));
        tblRegistroVenta.setComponentPopupMenu(jPopupMenuParaTblRegistrarVenta);
        tblRegistroVenta.getTableHeader().setResizingAllowed(false);
        tblRegistroVenta.getTableHeader().setReorderingAllowed(false);
        tblRegistroVenta.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblRegistroVentaMouseClicked(evt);
            }
        });
        jScrollPane3.setViewportView(tblRegistroVenta);

        jPanel2.add(jScrollPane3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 220, 880, 220));

        txtPrecio.setEditable(false);
        txtPrecio.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel2.add(txtPrecio, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 120, 110, 30));

        txtTotal.setEditable(false);
        txtTotal.setBorder(javax.swing.BorderFactory.createBevelBorder(javax.swing.border.BevelBorder.RAISED));
        jPanel2.add(txtTotal, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 170, 110, 30));

        btnGuardarModificacion.setBackground(new java.awt.Color(187, 230, 230));
        btnGuardarModificacion.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zimagenes_nuevo_registro/icons8-guardar-40.png"))); // NOI18N
        btnGuardarModificacion.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnGuardarModificacion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarModificacionActionPerformed(evt);
            }
        });
        jPanel2.add(btnGuardarModificacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 100, 80, 60));

        jLabel1.setBorder(javax.swing.BorderFactory.createTitledBorder("Fecha de Venta"));
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 250, 70));

        jLabel2.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos de Venta"));
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 580, 110));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zimagenes_nuevo_registro/icons8-calendario-40.png"))); // NOI18N
        jPanel2.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 30, -1, -1));

        jLabel4.setText("Cantidad:");
        jPanel2.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 180, -1, -1));

        lblGuardarModificacion.setText("Insertar Modificación");
        jPanel2.add(lblGuardarModificacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 170, -1, -1));

        jLabel6.setBorder(javax.swing.BorderFactory.createTitledBorder("Datos de Venta"));
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 10, 570, 70));

        jLabel7.setText("Cliente:");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 40, -1, -1));

        jLabel8.setText("Total:");
        jPanel2.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 180, -1, -1));

        jLabel9.setText("Producto:");
        jPanel2.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 130, -1, -1));

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zimagenes_nuevo_registro/icons8-payment-method-40.png"))); // NOI18N
        jPanel2.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 160, -1, -1));

        jLabel11.setText("Precio:");
        jPanel2.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 130, -1, -1));

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zimagenes_nuevo_registro/icons8-producto-40.png"))); // NOI18N
        jPanel2.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 110, -1, -1));

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zimagenes_nuevo_registro/icons8-crear-nuevo-40.png"))); // NOI18N
        jPanel2.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 160, -1, -1));

        jLabel14.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zimagenes_nuevo_registro/icons8-monedas-40.png"))); // NOI18N
        jPanel2.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 110, -1, -1));

        jLabel15.setText("ID Venta:");
        jPanel2.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 40, -1, -1));

        btnInsertar.setBackground(new java.awt.Color(187, 230, 230));
        btnInsertar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zimagenes/icons8-abajo-3-48.png"))); // NOI18N
        btnInsertar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnInsertar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInsertarActionPerformed(evt);
            }
        });
        jPanel2.add(btnInsertar, new org.netbeans.lib.awtextra.AbsoluteConstraints(780, 100, 70, 60));

        jLabel5.setText("Insertar");
        jLabel5.setToolTipText("");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 170, 50, -1));

        tpVentas.addTab("Nuevo/Modifcar", jPanel2);

        add(tpVentas, new org.netbeans.lib.awtextra.AbsoluteConstraints(-4, 0, 900, 500));

        jPanel3.setBackground(new java.awt.Color(187, 230, 230));
        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(javax.swing.BorderFactory.createTitledBorder(""), "Mantenimiento", javax.swing.border.TitledBorder.CENTER, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Segoe UI", 1, 12))); // NOI18N
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnImprimir.setBackground(new java.awt.Color(187, 230, 230));
        btnImprimir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zimagenes/icons8-impresora-40.png"))); // NOI18N
        btnImprimir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnImprimir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnImprimirActionPerformed(evt);
            }
        });
        jPanel3.add(btnImprimir, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 390, 70, 60));

        btnGuardar.setBackground(new java.awt.Color(187, 230, 230));
        btnGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zImagenes_RegisVenta/guardar.png"))); // NOI18N
        btnGuardar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        jPanel3.add(btnGuardar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 120, 70, 60));

        btnModificar.setBackground(new java.awt.Color(187, 230, 230));
        btnModificar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zImagenes_Administrador/edit.png"))); // NOI18N
        btnModificar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnModificarActionPerformed(evt);
            }
        });
        jPanel3.add(btnModificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 210, 70, 60));

        btnCancelar.setBackground(new java.awt.Color(187, 230, 230));
        btnCancelar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zimagenes/icons8-eliminar-25.png"))); // NOI18N
        btnCancelar.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });
        jPanel3.add(btnCancelar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 300, 70, 60));

        jLabel16.setText("Nuevo");
        jPanel3.add(jLabel16, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 90, 40, 30));

        btnNuevo.setBackground(new java.awt.Color(187, 230, 230));
        btnNuevo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/zImagenes_Administrador/nuevo.png"))); // NOI18N
        btnNuevo.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });
        jPanel3.add(btnNuevo, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, 70, 60));

        jLabel17.setText("Guardar");
        jPanel3.add(jLabel17, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 190, 50, -1));

        jLabel18.setText("Modificar");
        jPanel3.add(jLabel18, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 280, -1, -1));

        lblCancelar.setText("Cancelar");
        jPanel3.add(lblCancelar, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 370, -1, -1));

        jLabel20.setText("PDF");
        jPanel3.add(jLabel20, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 460, -1, -1));

        add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(900, 10, 120, 500));
    }// </editor-fold>//GEN-END:initComponents

    private void btnImprimirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnImprimirActionPerformed
        Cliente cliente = obtenerClientePorNombre(listaCliente, cbCliente.getSelectedItem().toString());
        pdf(cliente);
        btnImprimir.setEnabled(false);
    }//GEN-LAST:event_btnImprimirActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        String nombreCliente = cbCliente.getSelectedItem().toString();
        if (!controladorVenta.validarClienteSeleccionado(nombreCliente)) {
            JOptionPane.showMessageDialog(this, "Seleccione un cliente");
            return;
        }

        if (!controladorVenta.validarCantidadRegistrada(modelotblRegistroVenta)) {
            JOptionPane.showMessageDialog(this, "Agrega datos");
            return;
        }

        int rpta = JOptionPane.showOptionDialog(this, "¿Estas seguro que desea guardar?",
                "Mensaje de confirmacion", JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE, null, null, null);
        if (rpta != JOptionPane.YES_OPTION) {
            return;
        }

        Venta venta = construirVentaNuevo();
        if (venta == null) {
            return;
        }
        tblVenta.setEnabled(true);
        Venta ventaRealizada = gestorVenta.guardarVenta(venta);

        procesarDetalleVenta(ventaRealizada);
        JOptionPane.showMessageDialog(this, "venta se ha guardado correctamente");
        finalizarProceso("guardar");
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnModificarActionPerformed
        try {
            String nombreProducto = cbProducto.getSelectedItem().toString();
            if (!controladorVenta.validarClienteSeleccionado(nombreProducto)) {
                JOptionPane.showMessageDialog(this, "Seleccione un cliente");
                return;
            }
            if (!controladorVenta.validarCantidadRegistrada(modelotblRegistroVenta)) {
                JOptionPane.showMessageDialog(this, "Agrega datos");
                return;
            }

            Venta venta = construirVentaDesdeFormulario();
            gestorVenta.ActualizarVenta(venta);
            controladorVenta.reponerStockAnterior(venta.getIdVenta());

            procesarDetalleVenta(venta);
            tblVenta.setEnabled(true);
            finalizarProceso("modificar");
            JOptionPane.showMessageDialog(this, "Venta se ha guardado correctamente");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error al modificar la venta: " + e.getMessage());
            e.printStackTrace();
        }
    }//GEN-LAST:event_btnModificarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        //Si el boton guardar la modificacion esta visible, es porque el usuario
        //esta editando y por ende si le da al boton cancelar solo debe hacer eso
        if (btnGuardarModificacion.isVisible()) {
            btnGuardarModificacion.setVisible(false);
            tblRegistroVenta.clearSelection();
            cbProducto.setSelectedIndex(0);
            txtCantidad.setText("");
            return;
        }
        if (btnGuardar.isEnabled()) {
            int rpta = JOptionPane.showOptionDialog(this, "¿Estas seguro que desea cancelar la accion de guardar?",
                    "Mensaje de confirmacion", JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE, null, null, null);
            if (rpta != JOptionPane.YES_OPTION) {
                return;
            }

        }
        if (btnBuscar.isEnabled()) {
            botonGrupo.clearSelection();
        }

        tblVenta.setEnabled(true);
        tblRegistroVenta.setEnabled(true);

        tpVentas.setSelectedIndex(0);

        gestorVenta.ActualizarTablaVenta(modeloTblVenta);
        modelotblRegistroVenta.setRowCount(0);

        LimpiarTodoLosCampos();
        habilitarCampos(false);
        ActivarBotones("cancelar");
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnInsertarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInsertarActionPerformed
        double precio;
        double subTotal;
        String cantidadTexto = txtCantidad.getText().trim();
        String nombreProductoSeleccionado = cbProducto.getSelectedItem().toString();
        int cantidad;

        Producto productoActual;

        if (!controladorVenta.validarProductoSeleccionado(nombreProductoSeleccionado)) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto");
            return;
        }
        if (cantidadTexto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese una cantidad");
            return;
        }
        cantidad = controladorVenta.validarCantidadTexto(cantidadTexto);
        if (cantidad == -1) {
            JOptionPane.showMessageDialog(this, "Cantidad inválida");
            return;
        }

        productoActual = obtenerProductoPorNombre(listaProducto, nombreProductoSeleccionado);
        if (controladorVenta.sinStock(productoActual)) {
            JOptionPane.showMessageDialog(this, "No hay stock disponible para el producto: "
                    + productoActual.getNombre() + " - " + productoActual.getNombre_presentacion());
            return;
        }
        if (controladorVenta.stockInsuficiente(productoActual, cantidad)) {
            JOptionPane.showMessageDialog(this, "El producto " + productoActual.getNombre()
                    + " - " + productoActual.getNombre_presentacion()
                    + " cuenta con stock de: " + productoActual.getStock());
            return;
        }

        precio = productoActual.getPrecio_unitario();
        subTotal = cantidad * precio;
        //Si el producto q desea regisrar ya esta en la tabla devolvera true y ya no continuara
        if (controladorVenta.productoYaAgregadoATabla(productoActual, modelotblRegistroVenta)) {
            JOptionPane.showMessageDialog(this, "Ya se registro el producto: " + productoActual.getNombre() + " - " + productoActual.getNombre_presentacion());
            return;
        }

        Object[] fila = controladorVenta.crearRegistroVenta(productoActual, cantidad, subTotal);

        modelotblRegistroVenta.addRow(fila);//
        actualizarTotal();
        cbProducto.setSelectedIndex(0);
        txtCantidad.setText("");
    }//GEN-LAST:event_btnInsertarActionPerformed

    private void jMenuItemModificarTblVentasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemModificarTblVentasActionPerformed
        tpVentas.setSelectedIndex(1);

        habilitarCampos(true);
        tblVenta.setEnabled(false);
        tblRegistroVenta.setEnabled(true);
        int fila = tblVenta.getSelectedRow();
        int idVenta = Integer.parseInt(tblVenta.getValueAt(fila, 0).toString());
        gestorVenta.ActualizarTablaDetalleVentaXIdVenta(modelotblRegistroVenta, idVenta);
        ActivarBotones("menuItemModifcar");
    }//GEN-LAST:event_jMenuItemModificarTblVentasActionPerformed

    private void jMenuItemVerDetalleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemVerDetalleActionPerformed

        String textoId = txtIdVenta.getText().trim();
        if (textoId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione una fila");
            return;
        }
        btnImprimir.setEnabled(true);
        tpVentas.setSelectedIndex(1);
        ActivarBotones("verDetalle");
        int idVenta = Integer.parseInt(textoId);
        gestorVenta.ActualizarTablaDetalleVentaXIdVenta(modelotblRegistroVenta, idVenta);
    }//GEN-LAST:event_jMenuItemVerDetalleActionPerformed

    private void jMenuItemModificarDetalleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemModificarDetalleActionPerformed
        //Desactivamos la tabla de registro de ventas pq no queremos q el usuario 
        //pueda cambiar de fila al darle modificar
        btnGuardarModificacion.setVisible(true);
        lblGuardarModificacion.setVisible(true);
        //Si el boton guardar esta activado es porque estan creando una nueva venta
        //Por ende si quiere modificar mientras esta insertando ventas, solo debe
        //mostrar dicho detalle y mostrar el btn de guardarModificacion
        if (btnGuardar.isEnabled()) {
            MostrarDetalleSeleccionada();
            return;
        }
        tblRegistroVenta.setEnabled(false);
        //Si no se cumplen ninguna de esas condiciones es porque simplemente 
        //le dio a ver detalle y esta modificando
        btnInsertar.setEnabled(false);
        cbProducto.setEnabled(true);
        txtCantidad.setEnabled(true);
        btnImprimir.setEnabled(false);
        ActivarBotones("menuItemModifcar");
    }//GEN-LAST:event_jMenuItemModificarDetalleActionPerformed

    private void jMenuItemEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemEliminarActionPerformed
        if (txtIdVenta.getText().isEmpty()) {
            return;
        }
        int fila = tblVenta.getSelectedRow();
        int idventa = Integer.parseInt(tblVenta.getValueAt(fila, 0).toString());

        String cliente = tblVenta.getValueAt(fila, 2).toString();
        int rpta = JOptionPane.showOptionDialog(this, "¿Esta seguro de eliminar la venta n°" + idventa + " con el cliente " + cliente + "?",
                "Mensaje de confirmacion", JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE, null, null, null);

        if (rpta == JOptionPane.YES_OPTION) {
            int id = Integer.parseInt(txtIdVenta.getText());

            gestorVenta.EliminarVenta(idventa);
            gestorVenta.ActualizarTablaVenta(modeloTblVenta);

            LimpiarTodoLosCampos();

        }
    }//GEN-LAST:event_jMenuItemEliminarActionPerformed

    private void jMenuItemEliminartblRegistroVentasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemEliminartblRegistroVentasActionPerformed
        btnInsertar.setEnabled(false);
        int filaSeleccionada = tblRegistroVenta.getSelectedRow();
        if (filaSeleccionada == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una fila para eliminar");
            return;
        }

        //Si el boton guardar esta activado es porque , esta insertando nuevas ventas
        //por ende , no queremos que use nada de logica de BD por ende solo 
        //removemos la filla que ha seleccionado
        if (btnGuardar.isEnabled()) {
            int rpta = JOptionPane.showOptionDialog(this, "¿Esta seguro de eliminar el registro n°" + (filaSeleccionada + 1) + "?",
                    "Mensaje de confirmacion", JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE, null, null, null);
            if (rpta == JOptionPane.YES_OPTION) {
                modelotblRegistroVenta.removeRow(filaSeleccionada);
            }
            return;
        }
        //Si no se cumple esa condicion anterior es porque simplemente 
        //le dio a ver detalle y esta eliminando algo que ya esta en la BD
        int idDetalle = (int) tblRegistroVenta.getValueAt(filaSeleccionada, 0);
        int rpta = JOptionPane.showOptionDialog(this, "¿Esta seguro de eliminar el detalle de venta n°" + idDetalle + "?",
                "Mensaje de confirmacion", JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE, null, null, null);

        if (rpta == JOptionPane.YES_OPTION) {
            gestorVenta.EliminarDetalleVenta(idDetalle);

            LimpiarTodoLosCampos();
        }
    }//GEN-LAST:event_jMenuItemEliminartblRegistroVentasActionPerformed

    private void btnGuardarModificacionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarModificacionActionPerformed
        if ("---Seleccionar---".equals(cbProducto.getSelectedItem())) {
            JOptionPane.showMessageDialog(this, "Seleccione un producto");
            return;
        }
        if (txtCantidad.getText().trim().isEmpty() || Integer.parseInt(txtCantidad.getText().trim()) == 0) {
            JOptionPane.showMessageDialog(this, "Ingrese una cantidad");
            return;
        }
        int fila = tblRegistroVenta.getSelectedRow();

        Producto producto = obtenerProductoPorNombre(listaProducto, cbProducto.getSelectedItem().toString());
        if (controladorVenta.productoYaAgregadoATabla(producto, modelotblRegistroVenta)) {
            JOptionPane.showMessageDialog(this, "Ya se registro el producto: " + producto.getNombre() + " - " + producto.getNombre_presentacion());
            btnGuardarModificacion.setVisible(false);
            tblRegistroVenta.setEnabled(true);
            tblRegistroVenta.clearSelection();
            cbProducto.setSelectedIndex(0);
            txtCantidad.setText("");
            return;
        }

        int cantidad = Integer.parseInt(txtCantidad.getText().trim());
        double precio = Double.parseDouble(txtPrecio.getText());
        double subtotal = cantidad * precio;

        modelotblRegistroVenta.setValueAt(producto.getId_producto(), fila, 1);
        modelotblRegistroVenta.setValueAt(producto.getId_presentacion(), fila, 2);
        modelotblRegistroVenta.setValueAt(producto.getNombre(), fila, 3);
        modelotblRegistroVenta.setValueAt(producto.getNombre_presentacion(), fila, 4);
        modelotblRegistroVenta.setValueAt(cantidad, fila, 5);
        modelotblRegistroVenta.setValueAt(precio, fila, 6);
        modelotblRegistroVenta.setValueAt(subtotal, fila, 7);
        actualizarTotal();
        btnGuardarModificacion.setVisible(false);
        lblGuardarModificacion.setVisible(true);
        tblRegistroVenta.setEnabled(true);
    }//GEN-LAST:event_btnGuardarModificacionActionPerformed

    private void tblRegistroVentaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblRegistroVentaMouseClicked

        MostrarDetalleSeleccionada();

    }//GEN-LAST:event_tblRegistroVentaMouseClicked

    private void cbProductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbProductoActionPerformed
        if (cargandoProductos) {
            return; // ignora evento mientras recarga
        }
        Producto productoActual = obtenerProductoPorNombre(listaProducto, cbProducto.getSelectedItem().toString());

        if (productoActual == null) {
            txtPrecio.setText("");
            return;
        }

        txtPrecio.setText("" + productoActual.getPrecio_unitario());
    }//GEN-LAST:event_cbProductoActionPerformed

    private void tblVentaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblVentaMouseClicked

        MostrarVentaSeleccionada();
    }//GEN-LAST:event_tblVentaMouseClicked

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        String Buscar = txtBuscar.getText().trim();
        String nombreColumna = "";
        if (!rbNombreCliente.isSelected() && !rbFecha.isSelected() && !rbIdVenta.isSelected()) {
            JOptionPane.showMessageDialog(null, "Eliga un criterio de busqueda");
            return;
        }
        if (Buscar.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Rellenar el txt");
            return;
        }

        if (rbNombreCliente.isSelected()) {
            nombreColumna = "c.nombre_razonsocial";
        } else if (rbFecha.isSelected()) {
            nombreColumna = "fecha";
        } else if (rbIdVenta.isSelected()) {
            nombreColumna = "id_venta";
        }
        if (!gestorVenta.VerificarVentaEnBD(Buscar, nombreColumna)) {
            JOptionPane.showMessageDialog(null, "No se encontro el cliente");
            return;
        }
        gestorVenta.mostrarBusquedaTablaVentaDesdeBD(modeloTblVenta, Buscar, nombreColumna);
        ActivarBotones("buscar");
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
        tpVentas.setSelectedIndex(1);
        habilitarCampos(true);
        txtFecha.setText(Fecha());
        ActivarBotones("nuevo");
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void jMenuItemGenerarPDFActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItemGenerarPDFActionPerformed
        String textoId = txtIdVenta.getText().trim();
        if (textoId.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccione una fila");
            return;
        }
        int idVenta = Integer.parseInt(textoId);
        gestorVenta.ActualizarTablaDetalleVentaXIdVenta(modelotblRegistroVenta, idVenta);
        MostrarVentaSeleccionada(); 
        Cliente cliente = obtenerClientePorNombre(listaCliente, cbCliente.getSelectedItem().toString());
        pdf(cliente);
    }//GEN-LAST:event_jMenuItemGenerarPDFActionPerformed
    //METODOS ADICIONALES

    public void ActivarBotones(String nombreBoton) {
        if ("nuevo".equals(nombreBoton) || "insertar".equals(nombreBoton)) {
            btnNuevo.setEnabled(false);
            btnInsertar.setEnabled(true);
            btnGuardar.setEnabled(true);
            btnModificar.setEnabled(false);
            btnCancelar.setEnabled(true);
            btnBuscar.setEnabled(false);
        } else if ("guardar".equals(nombreBoton) || "modificar".equals(nombreBoton) || "cancelar".equals(nombreBoton) || "inicio".equals(nombreBoton)) {
            btnNuevo.setEnabled(true);
            btnInsertar.setEnabled(false);
            btnGuardar.setEnabled(false);
            btnModificar.setEnabled(false);
            btnCancelar.setEnabled(false);
            btnBuscar.setEnabled(true);
        } else if ("buscar".equals(nombreBoton)) {
            btnNuevo.setEnabled(false);
            btnInsertar.setEnabled(false);
            btnGuardar.setEnabled(false);
            btnModificar.setEnabled(false);
            btnCancelar.setEnabled(true);
            btnBuscar.setEnabled(true);
        } else if ("menuItemModifcar".equals(nombreBoton)) {
            btnNuevo.setEnabled(false);
            btnInsertar.setEnabled(true);
            btnGuardar.setEnabled(false);
            btnModificar.setEnabled(true);
            btnCancelar.setEnabled(true);
            btnBuscar.setEnabled(false);
        } else if ("verDetalle".equals(nombreBoton)) {
            btnNuevo.setEnabled(false);
            btnInsertar.setEnabled(false);
            btnGuardar.setEnabled(false);
            btnModificar.setEnabled(false);
            btnCancelar.setEnabled(true);
            btnBuscar.setEnabled(true);
        }
    }

    public void habilitarCampos(boolean habilitar) {
        cbCliente.setEnabled(habilitar);
        cbProducto.setEnabled(habilitar);
        txtCantidad.setEnabled(habilitar);
    }

    public void LimpiarTodoLosCampos() {
        txtIdVenta.setText("");
        txtFecha.setText("");
        cbCliente.setSelectedIndex(0);
        cbProducto.setSelectedIndex(0);

        txtCantidad.setText("");
        txtPrecio.setText("");
        txtTotal.setText("");
        txtBuscar.setText("");
    }

    public void cargarClientes() {
        listaCliente = gestorCliente.DevolverClientes();
        cbCliente.removeAllItems();
        cbCliente.addItem("---Seleccionar---");
        for (Cliente c : listaCliente) {
            cbCliente.addItem(c.getNombreRazonSocial());
        }
    }

    public void cargarProductos() {
        cargandoProductos = true;
        listaProducto = gestorProducto.devolverProductos();
        cbProducto.removeAllItems();
        cbProducto.addItem("---Seleccionar---");
        for (Producto p : listaProducto) {
            String texto = p.getNombre() + " - " + p.getNombre_presentacion();
            cbProducto.addItem(texto);
        }
        cargandoProductos = false;
    }

    public Producto obtenerProductoPorNombre(List<Producto> lista, String textoBuscado) {
        String texto;
        for (Producto p : lista) {
            texto = p.getNombre() + " - " + p.getNombre_presentacion();
            if (textoBuscado.equals(texto)) {
                return p;
            }
        }
        return null;
    }

    public Cliente obtenerClientePorNombre(List<Cliente> lista, String nombre) {
        for (Cliente c : lista) {
            if (nombre.equals(c.getNombreRazonSocial())) {
                return c;
            }
        }
        return null;
    }

    public void actualizarTotal() {
        double total = 0;
        for (int i = 0; i < modelotblRegistroVenta.getRowCount(); i++) {
            Object valor = modelotblRegistroVenta.getValueAt(i, 7);
            if (valor != null) {
                total += Double.parseDouble(valor.toString());
            }
        }
        txtTotal.setText(String.valueOf(total));
    }

    public String Fecha() {
        Date fecha = new Date();
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        return formato.format(fecha);
    }

    public void MostrarVentaSeleccionada() {
        int fila = tblVenta.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(null, "Debe seleccionar una venta para ver su detalle.");
            return;
        }
        txtIdVenta.setText(tblVenta.getValueAt(fila, 0).toString());
        txtFecha.setText(tblVenta.getValueAt(fila, 1).toString());
        cbCliente.setSelectedItem(tblVenta.getValueAt(fila, 2));
        txtTotal.setText(tblVenta.getValueAt(fila, 3).toString());

    }

    public void MostrarDetalleSeleccionada() {
        int fila = tblRegistroVenta.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(null, "Debe seleccionar una venta para ver su detalle.");
            return;
        }

        cbProducto.setSelectedItem(tblRegistroVenta.getValueAt(fila, 3) + " - " + tblRegistroVenta.getValueAt(fila, 4));
        txtCantidad.setText(tblRegistroVenta.getValueAt(fila, 5).toString());

    }

    private Venta construirVentaDesdeFormulario() {
        String nombreCliente = cbCliente.getSelectedItem().toString();
        Cliente cliente = obtenerClientePorNombre(listaCliente, nombreCliente);

        Venta venta = new Venta();
        venta.setIdCliente(cliente.getId_cliente());
        venta.setIdVenta(Integer.parseInt(txtIdVenta.getText()));
        venta.setTotal(Double.parseDouble(txtTotal.getText()));
        return venta;
    }

    private void procesarDetalleVenta(Venta venta) {
        for (int i = 0; i < tblRegistroVenta.getRowCount(); i++) {
            try {
                Object valIdDetalle = tblRegistroVenta.getValueAt(i, 0);
                DetalleVenta detalle = new DetalleVenta();
                detalle.setIdProducto(Integer.parseInt(tblRegistroVenta.getValueAt(i, 1).toString()));
                detalle.setIdPresentacion(Integer.parseInt(tblRegistroVenta.getValueAt(i, 2).toString()));
                detalle.setCantidad(Integer.parseInt(tblRegistroVenta.getValueAt(i, 5).toString()));
                detalle.setPrecioUnitario(Double.parseDouble(tblRegistroVenta.getValueAt(i, 6).toString()));
                detalle.setSubTotal(Double.parseDouble(tblRegistroVenta.getValueAt(i, 7).toString()));
                detalle.setIdVenta(venta.getIdVenta());

                if (valIdDetalle == null) {
                    gestorVenta.guardarDetalleVenta(detalle);
                } else {
                    detalle.setIdDetalle(Integer.parseInt(valIdDetalle.toString()));
                    gestorVenta.ActualizarDetalleVenta(detalle);
                }

                gestorProducto.descontarStock(detalle.getIdProducto(), detalle.getCantidad());

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Formato numérico incorrecto en la fila " + (i + 1));
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error en la fila " + (i + 1) + ": " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    private Venta construirVentaNuevo() {
        Venta venta = new Venta();

        try {
            String fechaTexto = txtFecha.getText();
            SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
            java.util.Date fechaUtil = formato.parse(fechaTexto);
            java.sql.Date fechaSQL = new java.sql.Date(fechaUtil.getTime());
            venta.setFecha(fechaSQL);
        } catch (ParseException e) {
            JOptionPane.showMessageDialog(this, "Fecha inválida, use formato dd/MM/yyyy");
            e.printStackTrace();
            return null;
        }

        String nombreCliente = cbCliente.getSelectedItem().toString();
        Cliente cliente = obtenerClientePorNombre(listaCliente, nombreCliente);
        venta.setIdCliente(cliente.getId_cliente());

        try {
            venta.setTotal(Double.parseDouble(txtTotal.getText()));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Total inválido");
            e.printStackTrace();
            return null;
        }

        return venta;
    }

    private void finalizarProceso(String modo) {
        cargarProductos();
        gestorVenta.ActualizarTablaVenta(modeloTblVenta);
        modelotblRegistroVenta.setRowCount(0);
        LimpiarTodoLosCampos();
        habilitarCampos(false);
        ActivarBotones(modo);
        tpVentas.setSelectedIndex(0);
    }

    public void pdf(Cliente cliente) {
        try {
            int idVenta=Integer.parseInt(txtIdVenta.getText());
            FileOutputStream archivo;
            File file = new File("src/pdf/venta"+idVenta+".pdf");
            archivo = new FileOutputStream(file);
            Document doc = new Document();
            PdfWriter.getInstance(doc, archivo);
            doc.open();
            Image img = Image.getInstance("src/zimagenes/semillaperuanalogo-removebg-preview.png");
            Paragraph fecha = new Paragraph();
            Font negrita = new Font(Font.FontFamily.TIMES_ROMAN, 12, Font.BOLD, BaseColor.BLUE);
            fecha.add(Chunk.NEWLINE);
            Date date = new Date();
            fecha.add("Factura: "+idVenta+"\n" + "Fecha: " + new SimpleDateFormat("dd-MM-yyyy").format(date) + "\n\n");

            PdfPTable encabezado = new PdfPTable(4);
            encabezado.setWidthPercentage(100);
            encabezado.getDefaultCell().setBorder(0);
            float[] columnaEncabezado = new float[]{50f, 30f, 70f, 40f};
            encabezado.setWidths(columnaEncabezado);
            encabezado.setHorizontalAlignment(Element.ALIGN_LEFT);
            encabezado.addCell(img);

            String ruc = "45678912345";
            String nom = "Semillas Peruanas";
            String tel = "986683859";
            String dir = "Lima";
            String ra = "Vida nutritiva";

            encabezado.addCell("");
            encabezado.addCell("Ruc: " + ruc + "\nNombre: " + nom + "\nTelefono: " + tel + "\nDireccion: " + dir + "\nRazon: " + ra);

            encabezado.addCell(fecha);
            doc.add(encabezado);

            Paragraph cli = new Paragraph();
 
            cli.add(Chunk.NEWLINE);
            cli.add("Datos de los clientes" + "\n\n");
            doc.add(cli);

            PdfPTable tablaCliente = new PdfPTable(4);
            tablaCliente.setWidthPercentage(100);
            tablaCliente.getDefaultCell().setBorder(0);
            float[] columnacliente = new float[]{30f, 50f, 30f, 40f};
            tablaCliente.setWidths(columnacliente);
            tablaCliente.setHorizontalAlignment(Element.ALIGN_LEFT);
            PdfPCell cl1 = new PdfPCell(new Phrase("Dni/Ruc", negrita));
            PdfPCell cl2 = new PdfPCell(new Phrase("Nombre", negrita));
            PdfPCell cl3 = new PdfPCell(new Phrase("Telefono", negrita));
            PdfPCell cl4 = new PdfPCell(new Phrase("Direccion", negrita));
            cl1.setBorder(0);
            cl2.setBorder(0);
            cl3.setBorder(0);
            cl4.setBorder(0);

            tablaCliente.addCell(cl1);
            tablaCliente.addCell(cl2);
            tablaCliente.addCell(cl3);
            tablaCliente.addCell(cl4);
            if (cliente.getRuc().equals("-----------")) {
                tablaCliente.addCell(cliente.getDni());
            } else if (cliente.getDni().equals("--------")) {
                tablaCliente.addCell(cliente.getRuc());
            }
            tablaCliente.addCell(cliente.getNombreRazonSocial());
            tablaCliente.addCell(cliente.getTelefono());
            tablaCliente.addCell(cliente.getDireccion());

            doc.add(tablaCliente);

            //productos
            PdfPTable tablaProductos = new PdfPTable(4);
            tablaProductos.setWidthPercentage(100);
            tablaProductos.getDefaultCell().setBorder(0);
            float[] columnaProducto = new float[]{15f, 25f, 15f, 20f};
            tablaProductos.setWidths(columnaProducto);
            tablaProductos.setHorizontalAlignment(Element.ALIGN_LEFT);
            PdfPCell pro1 = new PdfPCell(new Phrase("Cant", negrita));
            PdfPCell pro2 = new PdfPCell(new Phrase("Descripcion", negrita));
            PdfPCell pro3 = new PdfPCell(new Phrase("Precio unitario", negrita));
            PdfPCell pro4 = new PdfPCell(new Phrase("Subtotal", negrita));
            pro1.setBorder(0);
            pro2.setBorder(0);
            pro3.setBorder(0);
            pro4.setBorder(0);
            pro1.setBackgroundColor(BaseColor.CYAN);
            pro2.setBackgroundColor(BaseColor.CYAN);
            pro3.setBackgroundColor(BaseColor.CYAN);
            pro4.setBackgroundColor(BaseColor.CYAN);
            tablaProductos.addCell(pro1);
            tablaProductos.addCell(pro2);
            tablaProductos.addCell(pro3);
            tablaProductos.addCell(pro4);
            for (int i = 0; i < tblRegistroVenta.getRowCount(); i++) {
                String cantidad = tblRegistroVenta.getValueAt(i, 5).toString();
                String producto = tblRegistroVenta.getValueAt(i, 3)+" - "+tblRegistroVenta.getValueAt(i, 4).toString();
                String precio = tblRegistroVenta.getValueAt(i, 6).toString();
                String Subtotal = tblRegistroVenta.getValueAt(i, 7).toString();
                
                tablaProductos.addCell(cantidad);
                tablaProductos.addCell(producto);
                tablaProductos.addCell(precio);
                tablaProductos.addCell(Subtotal);
            }
            doc.add(tablaProductos);

            Paragraph info = new Paragraph();
            info.add(Chunk.NEWLINE);
            info.add("Total a pagar: " + txtTotal.getText());
            info.setAlignment(Element.ALIGN_RIGHT);
            doc.add(info);

            Paragraph firma = new Paragraph();
            firma.add(Chunk.NEWLINE);
            firma.add("Cancelacion y firma\n\n");
            firma.add("------------------------");
            firma.setAlignment(Element.ALIGN_CENTER);
            doc.add(firma);

            Paragraph mensaje = new Paragraph();
            mensaje.add(Chunk.NEWLINE);
            mensaje.add("Gracia por su compra");
            mensaje.setAlignment(Element.ALIGN_CENTER);
            doc.add(mensaje);

            doc.close();

            archivo.close();

            Desktop.getDesktop().open(file);
        } 
        catch(DocumentException | IOException ex){
            
            System.err.println("Error al generar pdf");
            ex.printStackTrace();
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnGuardarModificacion;
    private javax.swing.JButton btnImprimir;
    private javax.swing.JButton btnInsertar;
    private javax.swing.JButton btnModificar;
    private javax.swing.JButton btnNuevo;
    private javax.swing.JComboBox<String> cbCliente;
    private javax.swing.JComboBox<String> cbProducto;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JMenuItem jMenuItemEliminar;
    private javax.swing.JMenuItem jMenuItemEliminartblRegistroVentas;
    private javax.swing.JMenuItem jMenuItemGenerarPDF;
    private javax.swing.JMenuItem jMenuItemModificarDetalle;
    private javax.swing.JMenuItem jMenuItemModificarTblVentas;
    private javax.swing.JMenuItem jMenuItemVerDetalle;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPopupMenu jPopupMenuParaTblRegistrarVenta;
    private javax.swing.JPopupMenu jPopupMenuParatblVenta;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblCancelar;
    private javax.swing.JLabel lblGuardarModificacion;
    private javax.swing.JRadioButton rbFecha;
    private javax.swing.JRadioButton rbIdVenta;
    private javax.swing.JRadioButton rbNombreCliente;
    private javax.swing.JTable tblRegistroVenta;
    private javax.swing.JTable tblVenta;
    private javax.swing.JTabbedPane tpVentas;
    private javax.swing.JTextField txtBuscar;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JTextField txtFecha;
    private javax.swing.JTextField txtIdVenta;
    private javax.swing.JTextField txtPrecio;
    private javax.swing.JTextField txtTotal;
    // End of variables declaration//GEN-END:variables
}
