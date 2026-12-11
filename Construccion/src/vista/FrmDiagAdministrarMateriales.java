package vista;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.AdminMaterialesDB;
import modelo.Materiales;

public class FrmDiagAdministrarMateriales extends javax.swing.JDialog {
    DefaultTableModel modeloTabla;
    AdminMaterialesDB objADMMateriales = new AdminMaterialesDB();
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmDiagAdministrarMateriales.class.getName());


    public FrmDiagAdministrarMateriales(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocationRelativeTo(null);
        this.configurarTabla();         
        this.refrescarTabla();
    }
    
    private void configurarTabla() {
        String cabecera[] = {"ID", "Cód. Material", "Nombre", "Unidad Medida", "Tipo", "% IVA", "Precio Unit. Base"};
        String datos[][] = {};
        this.modeloTabla = new DefaultTableModel(datos, cabecera) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false; // Evita editar directamente la tabla
            }
        };
        this.tblListaDeContratistas4.setModel(this.modeloTabla);
    }
    
    private void refrescarTabla() {
        this.modeloTabla.setNumRows(0); // Limpiar tabla antes de llenarla

        String filaDeTabla[] = new String[7];

        for (Object obj : objADMMateriales.listarTodo()) {
            Materiales objMat = (Materiales) obj;
            
            filaDeTabla[0] = Integer.toString(objMat.getId());
            filaDeTabla[1] = objMat.getCodigo_material();
            filaDeTabla[2] = objMat.getNombre_material();
            filaDeTabla[3] = objMat.getUnidad_medida();
            filaDeTabla[4] = objMat.getTipo_material();
            filaDeTabla[5] = Integer.toString(objMat.getPorcentaje_iva());
            filaDeTabla[6] = Integer.toString(objMat.getPrecioUnitarioBase());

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
        tblListaDeContratistas4 = new javax.swing.JTable();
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
        jLabel14.setText("Administrar Materiales");

        tblListaDeContratistas4.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane7.setViewportView(tblListaDeContratistas4);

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
                .addGap(56, 56, 56)
                .addComponent(Agregar6)
                .addGap(30, 30, 30)
                .addComponent(Modificar)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
                .addComponent(Eliminar)
                .addGap(26, 26, 26)
                .addComponent(Salir)
                .addGap(77, 77, 77))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel7Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel14)
                .addGap(188, 188, 188))
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGap(144, 144, 144)
                        .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 351, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 526, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
        Materiales objMaterial = new Materiales();

        FrmDiagAdministrarMaterialesAgregar ventanaAgregar = new FrmDiagAdministrarMaterialesAgregar(null, true, objMaterial);
        ventanaAgregar.setLocationRelativeTo(null);
        ventanaAgregar.setVisible(true);

        if(objMaterial.getNombre_material() != null && !objMaterial.getNombre_material().isEmpty()) {
            objADMMateriales.insertar(objMaterial);
            this.refrescarTabla();
        }
    }//GEN-LAST:event_Agregar6ActionPerformed

    private void ModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ModificarActionPerformed
        int fila = this.tblListaDeContratistas4.getSelectedRow();

        if(fila >= 0){
            int id = Integer.parseInt(this.tblListaDeContratistas4.getValueAt(fila, 0).toString());

            Materiales objMaterial = new Materiales();
            objMaterial.setId(id);
            
            objMaterial = (Materiales) objADMMateriales.listarUno(objMaterial);

            FrmDiagAdministrarMaterialesModificar ventanaModificar = new FrmDiagAdministrarMaterialesModificar(null, true, objMaterial);
            ventanaModificar.setLocationRelativeTo(null);
            ventanaModificar.setVisible(true);

            objADMMateriales.actualizar(objMaterial);
            this.refrescarTabla();
        } else {
            JOptionPane.showMessageDialog(null, "¡Por favor, seleccione un material de la tabla para modificar!", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_ModificarActionPerformed

    private void EliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EliminarActionPerformed
        int fila = this.tblListaDeContratistas4.getSelectedRow();

        if(fila >= 0){
            int id = Integer.parseInt(this.tblListaDeContratistas4.getValueAt(fila, 0).toString());
            String nombreMaterial = this.tblListaDeContratistas4.getValueAt(fila, 2).toString();

            int respuesta = JOptionPane.showConfirmDialog(this, "¿Está seguro que quiere eliminar el material '" + nombreMaterial + "'?", "Eliminar Material", JOptionPane.YES_NO_OPTION);

            if (respuesta == JOptionPane.YES_OPTION) {
                Materiales objMaterial = new Materiales();
                objMaterial.setId(id);

                boolean sePudoEliminar = objADMMateriales.eliminar(objMaterial);

                if (sePudoEliminar) {
                    JOptionPane.showMessageDialog(this, "Material eliminado exitosamente.");
                } else {
                    JOptionPane.showMessageDialog(this, "No se puede eliminar este material.", "Error", JOptionPane.ERROR_MESSAGE);
                }

                this.refrescarTabla();
            }
        } else {
            JOptionPane.showMessageDialog(null, "¡Por favor, seleccione un material de la tabla para eliminar!", "Advertencia", JOptionPane.WARNING_MESSAGE);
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
                FrmDiagAdministrarMateriales dialog = new FrmDiagAdministrarMateriales(new javax.swing.JFrame(), true);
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
    private javax.swing.JTable tblListaDeContratistas4;
    // End of variables declaration//GEN-END:variables
}
