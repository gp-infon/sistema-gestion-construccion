package vista;

import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;
import modelo.AdminClienteDB;
import modelo.AdminEdificioDB;
import modelo.Cliente;
import modelo.Edificio;
import modelo.ItemComboBox;

public class FrmDiagAdministrarEdificioModificar extends javax.swing.JDialog {
    Edificio objEdificio;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmDiagAdministrarEdificioModificar.class.getName());
    
    public FrmDiagAdministrarEdificioModificar(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.objEdificio = new Edificio();
        ocultarCampoDuplicado();
        configurarFechas();
        cargarClientes();
        cargarEdificios();

        if (cmbEdificio.getItemCount() > 0) {
            jComboBox1ActionPerformed(null);
        }
        cmbEdificio.addActionListener(this::jComboBox1ActionPerformed);
        this.pack();
        this.setLocationRelativeTo(null);
    }

    public FrmDiagAdministrarEdificioModificar(java.awt.Frame parent, boolean modal, Edificio objEdificio) {
        super(parent, modal);
        initComponents();
        this.objEdificio = (objEdificio != null) ? objEdificio : new Edificio();
        ocultarCampoDuplicado();
        configurarFechas();
        cargarClientes();
        cargarEdificios();

        if (this.objEdificio.getCodigo_proyecto() != null) {
            for (int i = 0; i < cmbEdificio.getItemCount(); i++) {
                ItemComboBox item = cmbEdificio.getItemAt(i);
                if (this.objEdificio.getCodigo_proyecto().equals(item.getCodigo())) {
                    cmbEdificio.setSelectedIndex(i);
                    break;
                }
            }
            jComboBox1ActionPerformed(null);
        }
        mostrarDatosEdificio(this.objEdificio);
        
        cmbEdificio.addActionListener(this::jComboBox1ActionPerformed);
        this.pack();
        this.setLocationRelativeTo(null);
    }

    private void ocultarCampoDuplicado() {
        jLabel2.setVisible(false);
        txtEdificio_proyecto_Codigo_proyecto.setVisible(false);
    }

    private void mostrarDatosEdificio(Edificio edi) {
        if (edi != null) {
            for (int i = 0; i < cmbCliente.getItemCount(); i++) {
                ItemComboBox item = cmbCliente.getItemAt(i);
                if (item.getId() == edi.getCliente_id()) {
                    cmbCliente.setSelectedIndex(i);
                    break;
                }
            }

            this.txtDireccion_terreno.setText(edi.getDireccion_terreno());
            this.txtNumeroPisos.setText(String.valueOf(edi.getNumeroPisos()));
            this.txtTipo_edificio.setText(edi.getTipo_edificio());

            try {
                SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                if (edi.getFecha_inicio() != null && !edi.getFecha_inicio().isEmpty()) {
                    this.jDateChooser1.setDate(sdf.parse(edi.getFecha_inicio()));
                }
                if (edi.getFecha_final() != null && !edi.getFecha_final().isEmpty()) {
                    this.jDateChooser2.setDate(sdf.parse(edi.getFecha_final()));
                }
            } catch (Exception e) {
                logger.log(java.util.logging.Level.WARNING, "No se pudieron cargar las fechas: " + e.getMessage());
            }
        }
    }
    
    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {
        ItemComboBox itemSeleccionado = (ItemComboBox) this.cmbEdificio.getSelectedItem();
        if (itemSeleccionado != null) {
            AdminEdificioDB objEdiDB = new AdminEdificioDB();
            Edificio aux = new Edificio();
            aux.setCodigo_proyecto(itemSeleccionado.getCodigo());
            aux = (Edificio) objEdiDB.listarUno(aux);

            if (aux != null) {
                this.objEdificio.setCodigo_proyecto(aux.getCodigo_proyecto());
                this.objEdificio.setCliente_id(aux.getCliente_id());
                this.objEdificio.setDireccion_terreno(aux.getDireccion_terreno());
                this.objEdificio.setFecha_inicio(aux.getFecha_inicio());
                this.objEdificio.setFecha_final(aux.getFecha_final());
                this.objEdificio.setNumeroPisos(aux.getNumeroPisos());
                this.objEdificio.setTipo_edificio(aux.getTipo_edificio());
                
                mostrarDatosEdificio(aux);
            }
        }
    }
    
    private void configurarFechas() {
        jDateChooser1.setDateFormatString("yyyy-MM-dd");
        jDateChooser2.setDateFormatString("yyyy-MM-dd");
    }
    
    private void cargarClientes() {
        AdminClienteDB objCliDB = new AdminClienteDB();
        cmbCliente.removeAllItems();

        for (Object obj : objCliDB.listarTodo()) {
            Cliente cli = (Cliente) obj;

            ItemComboBox item = new ItemComboBox();
            item.setId(cli.getId());
            item.setItem(cli.getNumero_doc() + " - " + cli.getNombresYapellidos());

            cmbCliente.addItem(item);
        }
    }

    private void cargarEdificios() {
        AdminEdificioDB objEdiDB = new AdminEdificioDB();
        cmbEdificio.removeAllItems();

        for (Object obj : objEdiDB.listarTodo()) {
            Edificio edi = (Edificio) obj;

            ItemComboBox item = new ItemComboBox();
            item.setCodigo(edi.getCodigo_proyecto());
            item.setItem(edi.getCodigo_proyecto() + " - " + edi.getTipo_edificio());

            cmbEdificio.addItem(item);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPasswordField1 = new javax.swing.JPasswordField();
        jPanel4 = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel22 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        Aceptar3 = new javax.swing.JButton();
        Cancelar = new javax.swing.JButton();
        txtDireccion_terreno = new javax.swing.JTextField();
        jLabel25 = new javax.swing.JLabel();
        jLabel26 = new javax.swing.JLabel();
        txtNumeroPisos = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        txtTipo_edificio = new javax.swing.JTextField();
        cmbEdificio = new javax.swing.JComboBox<>();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        jDateChooser2 = new com.toedter.calendar.JDateChooser();
        cmbCliente = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        txtEdificio_proyecto_Codigo_proyecto = new javax.swing.JTextField();

        jPasswordField1.setText("jPasswordField1");

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel4.setBackground(new java.awt.Color(51, 51, 51));

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setText("Acerca de Proyecto Construccion");

        jLabel20.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(255, 255, 255));
        jLabel20.setText("Modificar Edificio");

        jLabel21.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(255, 255, 255));
        jLabel21.setText("Cliente id:");

        jLabel22.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel22.setForeground(new java.awt.Color(255, 255, 255));
        jLabel22.setText("codigo proyecto:");

        jLabel23.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(255, 255, 255));
        jLabel23.setText("Direccion terreno:");

        jLabel24.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(255, 255, 255));
        jLabel24.setText("Fecha inicio:");

        Aceptar3.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        Aceptar3.setText("Aceptar");
        Aceptar3.addActionListener(this::Aceptar3ActionPerformed);

        Cancelar.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        Cancelar.setText("Cancelar");
        Cancelar.addActionListener(this::CancelarActionPerformed);

        jLabel25.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel25.setForeground(new java.awt.Color(255, 255, 255));
        jLabel25.setText("Fecha final:");

        jLabel26.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(255, 255, 255));
        jLabel26.setText("Numero pisos:");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Tipo edificio:");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Codigo:");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(78, 78, 78)
                        .addComponent(jLabel19))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(118, 118, 118)
                        .addComponent(jLabel20))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtEdificio_proyecto_Codigo_proyecto))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel26)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtNumeroPisos))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtTipo_edificio))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel24)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jDateChooser1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel21)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cmbCliente, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel23)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtDireccion_terreno, javax.swing.GroupLayout.DEFAULT_SIZE, 211, Short.MAX_VALUE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel25)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jDateChooser2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel22)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cmbEdificio, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGap(40, 40, 40)
                                .addComponent(Aceptar3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(Cancelar)
                                .addGap(41, 41, 41)))))
                .addContainerGap(31, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel19)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel21)
                    .addComponent(cmbCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(cmbEdificio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel22, javax.swing.GroupLayout.Alignment.TRAILING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtDireccion_terreno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel23))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel24)
                    .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel25, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jDateChooser2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtNumeroPisos, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel26))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtTipo_edificio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(txtEdificio_proyecto_Codigo_proyecto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Cancelar)
                    .addComponent(Aceptar3))
                .addContainerGap(17, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Aceptar3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Aceptar3ActionPerformed
        try {
            ItemComboBox itemSeleccionado = (ItemComboBox) this.cmbEdificio.getSelectedItem();
            ItemComboBox clienteSeleccionado = (ItemComboBox) this.cmbCliente.getSelectedItem();

            if (itemSeleccionado == null || clienteSeleccionado == null) {
                JOptionPane.showMessageDialog(this, "Seleccione un proyecto y un cliente válidos.", "Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            Date fechaInicioDate = jDateChooser1.getDate();
            Date fechaFinalDate = jDateChooser2.getDate();

            if (fechaInicioDate == null || fechaFinalDate == null) {
                JOptionPane.showMessageDialog(this, "Por favor, seleccione la fecha de inicio y la fecha de final.", "Fecha requerida", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String direccion_terreno = this.txtDireccion_terreno.getText().trim();
            String tipo_edificio = this.txtTipo_edificio.getText().trim();

            if (direccion_terreno.isEmpty() || tipo_edificio.isEmpty()) {
                JOptionPane.showMessageDialog(this, "La dirección del terreno y el tipo de edificio son obligatorios.", "Validación", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int numeroPisos = Integer.parseInt(this.txtNumeroPisos.getText().trim());
            if (numeroPisos <= 0) {
                JOptionPane.showMessageDialog(this, "El número de pisos debe ser mayor a cero.", "Validación", JOptionPane.WARNING_MESSAGE);
                return;
            }

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String fecha_inicio = sdf.format(fechaInicioDate);
            String fecha_final = sdf.format(fechaFinalDate);

            int cliente_id = clienteSeleccionado.getId();
            String codigo_proyecto = itemSeleccionado.getCodigo();

            this.objEdificio.setCliente_id(cliente_id);
            this.objEdificio.setCodigo_proyecto(codigo_proyecto);
            this.objEdificio.setDireccion_terreno(direccion_terreno);
            this.objEdificio.setNumeroPisos(numeroPisos);
            this.objEdificio.setTipo_edificio(tipo_edificio);
            this.objEdificio.setFecha_inicio(fecha_inicio);
            this.objEdificio.setFecha_final(fecha_final);

            AdminEdificioDB objEdiDB = new AdminEdificioDB();
            if (objEdiDB.actualizar(this.objEdificio)) {
                itemSeleccionado.setItem(codigo_proyecto + " - " + tipo_edificio);
                this.cmbEdificio.repaint();
                JOptionPane.showMessageDialog(this, "Edificio modificado con éxito. Puede seleccionar otro proyecto o presionar Cancelar para volver a la tabla.");
            } else {
                JOptionPane.showMessageDialog(this, "No se pudo actualizar el edificio. Verifique los datos ingresados.", "Error de actualización", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Error: 'N° Pisos' debe ser un número entero sin letras ni espacios.", "Error de validación", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Ocurrió un error al modificar: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_Aceptar3ActionPerformed

    private void CancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CancelarActionPerformed
        this.dispose();
    }//GEN-LAST:event_CancelarActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                FrmDiagAdministrarEdificioModificar dialog = new FrmDiagAdministrarEdificioModificar(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Aceptar3;
    private javax.swing.JButton Cancelar;
    private javax.swing.JComboBox<ItemComboBox> cmbCliente;
    private javax.swing.JComboBox<ItemComboBox> cmbEdificio;
    private com.toedter.calendar.JDateChooser jDateChooser1;
    private com.toedter.calendar.JDateChooser jDateChooser2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel22;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel25;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JTextField txtDireccion_terreno;
    private javax.swing.JTextField txtEdificio_proyecto_Codigo_proyecto;
    private javax.swing.JTextField txtNumeroPisos;
    private javax.swing.JTextField txtTipo_edificio;
    // End of variables declaration//GEN-END:variables
}
