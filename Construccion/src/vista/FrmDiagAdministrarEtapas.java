package vista;

import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.AdminEtapasDB;
import modelo.Etapas;

public class FrmDiagAdministrarEtapas extends javax.swing.JDialog {
    
    DefaultTableModel modeloTabla;
    AdminEtapasDB objADMEtapas = new AdminEtapasDB();
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmDiagAdministrarEtapas.class.getName());

    public FrmDiagAdministrarEtapas(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocationRelativeTo(null);
        this.configurarTabla();         
        this.refrescarTabla();
    }

    private void configurarTabla() {
        String cabecera[] = {"ID", "Cód. Proyecto", "Nombre Etapa", "Fecha Inicio", "Fecha Fin", "Costo Mano Obra", "Costo Materiales"};
        String datos[][] = {};
        this.modeloTabla = new DefaultTableModel(datos, cabecera) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };
        this.tblListaDeContratistas4.setModel(this.modeloTabla);
    }
    
    private void refrescarTabla() {
        this.modeloTabla.setNumRows(0);

        String filaDeTabla[] = new String[7];

        for (Object obj : objADMEtapas.listarTodo()) {
            Etapas objEta = (Etapas) obj;
            
            filaDeTabla[0] = Integer.toString(objEta.getId());
            filaDeTabla[1] = objEta.getCodigo_proyecto();
            filaDeTabla[2] = objEta.getNombre_etapa();
            filaDeTabla[3] = objEta.getFecha_inicio();
            filaDeTabla[4] = objEta.getFecha_fin();
            filaDeTabla[5] = Integer.toString(objEta.getCostoManoDeObra());
            filaDeTabla[6] = Integer.toString(objEta.getMateriales_etapa());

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
        jLabel14.setText("Administrar Etapas");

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
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel14)
                .addGap(188, 188, 188))
            .addGroup(jPanel7Layout.createSequentialGroup()
                .addGroup(jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGap(87, 87, 87)
                        .addComponent(Agregar6)
                        .addGap(18, 18, 18)
                        .addComponent(Modificar)
                        .addGap(18, 18, 18)
                        .addComponent(Eliminar)
                        .addGap(18, 18, 18)
                        .addComponent(Salir))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGap(144, 144, 144)
                        .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 351, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel7Layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addComponent(jScrollPane7, javax.swing.GroupLayout.PREFERRED_SIZE, 524, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(30, Short.MAX_VALUE))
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
        Etapas objEtapas = new Etapas();

        FrmDiagAdministrarEtapasAgregar ventanaAgregar = new FrmDiagAdministrarEtapasAgregar(null, true, objEtapas);
        ventanaAgregar.setLocationRelativeTo(null);
        ventanaAgregar.setVisible(true);

        // Se valida que la etapa tenga nombre por si el usuario le dio a "Cancelar"
        if(objEtapas.getNombre_etapa() != null && !objEtapas.getNombre_etapa().isEmpty()) {
            objADMEtapas.insertar(objEtapas);
            this.refrescarTabla();
        }
    }//GEN-LAST:event_Agregar6ActionPerformed

    private void ModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ModificarActionPerformed
        int fila = this.tblListaDeContratistas4.getSelectedRow();

        if(fila >= 0){
            int id = Integer.parseInt(this.tblListaDeContratistas4.getValueAt(fila, 0).toString());

            Etapas objEtapas = new Etapas();
            objEtapas.setId(id);
            
            objEtapas = (Etapas) objADMEtapas.listarUno(objEtapas);

            FrmDiagAdministrarEtapasModificar ventanaModificar = new FrmDiagAdministrarEtapasModificar(null, true, objEtapas);
            ventanaModificar.setLocationRelativeTo(null);
            ventanaModificar.setVisible(true);

            objADMEtapas.actualizar(objEtapas);
            this.refrescarTabla();
        } else {
            JOptionPane.showMessageDialog(null, "¡Por favor, seleccione una fila de la tabla para modificar!", "Advertencia", JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_ModificarActionPerformed

    private void EliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_EliminarActionPerformed
        int fila = this.tblListaDeContratistas4.getSelectedRow();

        if(fila >= 0){
            int id = Integer.parseInt(this.tblListaDeContratistas4.getValueAt(fila, 0).toString());
            String nombreEtapa = this.tblListaDeContratistas4.getValueAt(fila, 2).toString(); // Extraer el nombre para el mensaje

            int respuesta = JOptionPane.showConfirmDialog(this, "¿Está seguro que quiere eliminar la etapa '" + nombreEtapa + "'?", "Eliminar Etapa", JOptionPane.YES_NO_OPTION);

            if (respuesta == JOptionPane.YES_OPTION) {
                Etapas objEtapas = new Etapas();
                objEtapas.setId(id);

                boolean sePudoEliminar = objADMEtapas.eliminar(objEtapas);

                if (sePudoEliminar) {
                    JOptionPane.showMessageDialog(this, "Etapa eliminada exitosamente.");
                } else {
                    JOptionPane.showMessageDialog(this, "No se puede eliminar esta etapa de la base de datos.", "Error", JOptionPane.ERROR_MESSAGE);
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
                FrmDiagAdministrarEtapas dialog = new FrmDiagAdministrarEtapas(new javax.swing.JFrame(), true);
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
