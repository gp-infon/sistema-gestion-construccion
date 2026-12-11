package vista;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.AdminEdificioDB;
import modelo.Edificio;

    public class FrmDiagAdministrarEdificio extends javax.swing.JDialog {
        DefaultTableModel modeloTabla;
        AdminEdificioDB objADMEdificio = new AdminEdificioDB();
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmDiagAdministrarEdificio.class.getName());


    public FrmDiagAdministrarEdificio(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocationRelativeTo(null);
        this.configurarTabla();         
        this.refrescarTabla();
    }
    
    private void configurarTabla() {
        String cabecera[] = {"Código Proyecto", "Cliente ID", "Dirección", "Fecha Inicio", "Fecha Final", "N° Pisos", "Tipo Edificio"};
        String datos[][] = {};
        this.modeloTabla = new DefaultTableModel(datos, cabecera) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        this.tblListaDeEdificios.setModel(this.modeloTabla);
    }
    
    private void refrescarTabla() {
        this.modeloTabla.setNumRows(0);

        String filaDeTabla[] = new String[7];

        for (Object obj : objADMEdificio.listarTodo()) {
            Edificio objEd = (Edificio) obj;
            
            filaDeTabla[0] = objEd.getCodigo_proyecto();
            filaDeTabla[1] = Integer.toString(objEd.getCliente_id());
            filaDeTabla[2] = objEd.getDireccion_terreno();
            filaDeTabla[3] = objEd.getFecha_inicio();
            filaDeTabla[4] = objEd.getFecha_final();
            filaDeTabla[5] = Integer.toString(objEd.getNumeroPisos());
            filaDeTabla[6] = objEd.getTipo_edificio();

            this.modeloTabla.addRow(filaDeTabla);
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel7 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jScrollPane7 = new javax.swing.JScrollPane();
        tblListaDeEdificios = new javax.swing.JTable();
        Agregar6 = new javax.swing.JButton();
        Modificar = new javax.swing.JButton();
        Eliminar = new javax.swing.JButton();
        Salir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel7.setBackground(new java.awt.Color(51, 51, 51));

        jLabel13.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(255, 255, 255));
        jLabel13.setText("Acerca de proyecto construccion");

        jLabel14.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(255, 255, 255));
        jLabel14.setText("Administrar Edificio");

        tblListaDeEdificios.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane7.setViewportView(tblListaDeEdificios);

        Agregar6.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        Agregar6.setText("Agregar");
        Agregar6.addActionListener(this::Agregar6ActionPerformed);

        Modificar.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        Modificar.setText("Modificar");
        Modificar.addActionListener(this::ModificarActionPerformed);

        Eliminar.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        Eliminar.setText("Eliminar");
        Eliminar.addActionListener(this::EliminarActionPerformed);

        Salir.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        Salir.setText("Salir");
        Salir.addActionListener(this::SalirActionPerformed);

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap(18, Short.MAX_VALUE)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                        .addComponent(jLabel14)
                        .addGap(188, 188, 188))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                        .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 548, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(16, 16, 16))))
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(144, 144, 144)
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 351, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(56, 56, 56)
                .addComponent(Agregar6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Modificar)
                .addGap(26, 26, 26)
                .addComponent(Eliminar)
                .addGap(40, 40, 40)
                .addComponent(Salir)
                .addGap(57, 57, 57))
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 33, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel14, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 192, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Agregar6)
                    .addComponent(Modificar)
                    .addComponent(Eliminar)
                    .addComponent(Salir))
                .addContainerGap(39, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Agregar6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Agregar6ActionPerformed
        Edificio objEdificio = new Edificio();

        FrmDiagAdministrarEdificioAgregar ventanaAgregar = new FrmDiagAdministrarEdificioAgregar(null, true, objEdificio);
        ventanaAgregar.setLocationRelativeTo(null);
        ventanaAgregar.setVisible(true);

        if(objEdificio.getCodigo_proyecto() != null && !objEdificio.getCodigo_proyecto().isEmpty()) {
            objADMEdificio.insertar(objEdificio);
            this.refrescarTabla();
        }
    }//GEN-LAST:event_Agregar6ActionPerformed

    private void ModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ModificarActionPerformed
        int fila = this.tblListaDeEdificios.getSelectedRow();

        if(fila >= 0){
            String codigoProyecto = this.tblListaDeEdificios.getValueAt(fila, 0).toString();

            Edificio objEdificio = new Edificio();
            objEdificio.setCodigo_proyecto(codigoProyecto);
            
            objEdificio = (Edificio) objADMEdificio.listarUno(objEdificio);

            FrmDiagAdministrarEdificioModificar ventanaModificar = new FrmDiagAdministrarEdificioModificar(null, true, objEdificio);
            ventanaModificar.setLocationRelativeTo(null);
            ventanaModificar.setVisible(true);

            objADMEdificio.actualizar(objEdificio);
            this.refrescarTabla();
        } else {
            JOptionPane.showMessageDialog(null, "¡Por favor, seleccione una fila de la tabla para modificar!", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_ModificarActionPerformed

    private void EliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EliminarActionPerformed
        int fila = this.tblListaDeEdificios.getSelectedRow();

        if(fila >= 0){
            String codigoProyecto = this.tblListaDeEdificios.getValueAt(fila, 0).toString();

            int respuesta = JOptionPane.showConfirmDialog(this, "¿Está seguro que quiere eliminar el edificio con código " + codigoProyecto + "?", "Eliminar Edificio", JOptionPane.YES_NO_OPTION);

            if (respuesta == JOptionPane.YES_OPTION) {
                Edificio objEdificio = new Edificio();
                objEdificio.setCodigo_proyecto(codigoProyecto);

                boolean sePudoEliminar = objADMEdificio.eliminar(objEdificio);

                if (sePudoEliminar) {
                    JOptionPane.showMessageDialog(this, "Edificio eliminado exitosamente.");
                } else {
                    JOptionPane.showMessageDialog(this, "No se puede eliminar este edificio porque podría estar vinculado a otros registros.", "Error de Base de Datos", JOptionPane.ERROR_MESSAGE);
                }

                this.refrescarTabla();
            }
        } else {
            JOptionPane.showMessageDialog(null, "¡Por favor, seleccione una fila de la tabla para eliminar!", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_EliminarActionPerformed

    private void SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SalirActionPerformed
        this.dispose();//Solo cierra la ventana
    }//GEN-LAST:event_SalirActionPerformed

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
                FrmDiagAdministrarEdificio dialog = new FrmDiagAdministrarEdificio(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton Agregar6;
    private javax.swing.JButton Eliminar;
    private javax.swing.JButton Modificar;
    private javax.swing.JButton Salir;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JScrollPane jScrollPane7;
    private javax.swing.JTable tblListaDeEdificios;
    // End of variables declaration//GEN-END:variables
}
