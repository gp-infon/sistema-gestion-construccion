package vista;

import javax.swing.JOptionPane;
import modelo.AdminMaterialesDB;
import modelo.ItemComboBox;
import modelo.Materiales;

public class FrmDiagAdministrarMaterialesModificar extends javax.swing.JDialog {
    Materiales objMaterial;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmDiagAdministrarMaterialesModificar.class.getName());

    public FrmDiagAdministrarMaterialesModificar(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocationRelativeTo(null);
        this.objMaterial = new Materiales();
        
        cargarTiposMaterial();
        cargarMateriales();
        if (cmbListaRoles.getItemCount() > 0) {
            cmbListaRolesActionPerformed(null);
        }
        cmbListaRoles.addActionListener(this::cmbListaRolesActionPerformed);
    }
    
    public FrmDiagAdministrarMaterialesModificar(java.awt.Frame parent, boolean modal, Materiales objMaterial) {
        super(parent, modal);
        initComponents();
        this.setLocationRelativeTo(null);
        this.objMaterial = (objMaterial != null) ? objMaterial : new Materiales();
        
        cargarTiposMaterial();
        cargarMateriales();
        
        if (objMaterial != null) {
            this.txtCodigo_material.setText(objMaterial.getCodigo_material());
            this.txtNombre_material.setText(objMaterial.getNombre_material());
            this.cmbMateriales.setText(objMaterial.getUnidad_medida());
            seleccionarTipoMaterial(objMaterial.getTipo_material());
            this.txtPorcentaje_iva.setText(String.valueOf(objMaterial.getPorcentaje_iva()));
            this.txtPrecioUnitarioBase.setText(String.valueOf(objMaterial.getPrecioUnitarioBase()));
        }
        
        cmbListaRoles.addActionListener(this::cmbListaRolesActionPerformed);
    }

    private void cargarTiposMaterial() {
        this.cmbTipo_material.removeAllItems();

        ItemComboBox itemNacional = new ItemComboBox();
        itemNacional.setCodigo("Nacional");
        itemNacional.setItem("Nacional");
        this.cmbTipo_material.addItem(itemNacional);

        ItemComboBox itemImportado = new ItemComboBox();
        itemImportado.setCodigo("Importado");
        itemImportado.setItem("Importado");
        this.cmbTipo_material.addItem(itemImportado);
    }

    private void seleccionarTipoMaterial(String tipo) {
        if (tipo == null) {
            return;
        }
        for (int i = 0; i < cmbTipo_material.getItemCount(); i++) {
            ItemComboBox item = cmbTipo_material.getItemAt(i);
            if (item != null && item.getCodigo().equalsIgnoreCase(tipo.trim())) {
                cmbTipo_material.setSelectedIndex(i);
                break;
            }
        }
    }

    private void cargarMateriales() {
        AdminMaterialesDB objMatDB = new AdminMaterialesDB();
        cmbListaRoles.removeAllItems();

        for (Object obj : objMatDB.listarTodo()) {
            Materiales mat = (Materiales) obj;

            ItemComboBox item = new ItemComboBox();
            item.setId(mat.getId());
            item.setItem(mat.getId() + " - " + mat.getNombre_material());

            cmbListaRoles.addItem(item);

            if (this.objMaterial != null && mat.getId() == this.objMaterial.getId()) {
                cmbListaRoles.setSelectedItem(item);
            }
        }
    }

    private void cmbListaRolesActionPerformed(java.awt.event.ActionEvent evt) {
        ItemComboBox itemSeleccionado = (ItemComboBox) this.cmbListaRoles.getSelectedItem();
        if (itemSeleccionado != null) {
            AdminMaterialesDB objMatDB = new AdminMaterialesDB();
            Materiales aux = new Materiales();
            aux.setId(itemSeleccionado.getId());
            aux = (Materiales) objMatDB.listarUno(aux);

            if (aux != null) {
                this.objMaterial.setId(aux.getId());
                this.txtCodigo_material.setText(aux.getCodigo_material());
                this.txtNombre_material.setText(aux.getNombre_material());
                this.cmbMateriales.setText(aux.getUnidad_medida());
                seleccionarTipoMaterial(aux.getTipo_material());
                this.txtPorcentaje_iva.setText(String.valueOf(aux.getPorcentaje_iva()));
                this.txtPrecioUnitarioBase.setText(String.valueOf(aux.getPrecioUnitarioBase()));
            }
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel6 = new javax.swing.JPanel();
        jLabel31 = new javax.swing.JLabel();
        jLabel32 = new javax.swing.JLabel();
        jLabel33 = new javax.swing.JLabel();
        jLabel34 = new javax.swing.JLabel();
        jLabel35 = new javax.swing.JLabel();
        jLabel36 = new javax.swing.JLabel();
        Aceptar5 = new javax.swing.JButton();
        Cancelar = new javax.swing.JButton();
        txtCodigo_material = new javax.swing.JTextField();
        txtNombre_material = new javax.swing.JTextField();
        cmbMateriales = new javax.swing.JTextField();
        jLabel37 = new javax.swing.JLabel();
        jLabel38 = new javax.swing.JLabel();
        txtPorcentaje_iva = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        txtPrecioUnitarioBase = new javax.swing.JTextField();
        cmbListaRoles = new javax.swing.JComboBox<>();
        cmbTipo_material = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel6.setBackground(new java.awt.Color(51, 51, 51));

        jLabel31.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel31.setForeground(new java.awt.Color(255, 255, 255));
        jLabel31.setText("Acerca de Proyecto Construccion");

        jLabel32.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel32.setForeground(new java.awt.Color(255, 255, 255));
        jLabel32.setText("Modificar Materiales");

        jLabel33.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel33.setForeground(new java.awt.Color(255, 255, 255));
        jLabel33.setText("Id:");

        jLabel34.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel34.setForeground(new java.awt.Color(255, 255, 255));
        jLabel34.setText("codigo material:");

        jLabel35.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel35.setForeground(new java.awt.Color(255, 255, 255));
        jLabel35.setText("Nombre material:");

        jLabel36.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel36.setForeground(new java.awt.Color(255, 255, 255));
        jLabel36.setText("Unidad medida:");

        Aceptar5.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        Aceptar5.setText("Aceptar");
        Aceptar5.addActionListener(this::Aceptar5ActionPerformed);

        Cancelar.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        Cancelar.setText("Cancelar");
        Cancelar.addActionListener(this::CancelarActionPerformed);

        txtCodigo_material.addActionListener(this::txtCodigo_materialActionPerformed);

        jLabel37.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel37.setForeground(new java.awt.Color(255, 255, 255));
        jLabel37.setText("Tipo material:");

        jLabel38.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel38.setForeground(new java.awt.Color(255, 255, 255));
        jLabel38.setText("Porcentaje iva:");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Precio unitario base:");

        cmbTipo_material.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(78, 78, 78)
                        .addComponent(jLabel31))
                    .addGroup(jPanel6Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addComponent(jLabel38)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtPorcentaje_iva))
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addComponent(jLabel35)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtNombre_material))
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addComponent(jLabel34)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtCodigo_material))
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addComponent(jLabel33)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cmbMateriales))
                            .addGroup(jPanel6Layout.createSequentialGroup()
                                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel6Layout.createSequentialGroup()
                                        .addComponent(jLabel37)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cmbTipo_material, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addGroup(jPanel6Layout.createSequentialGroup()
                                        .addComponent(jLabel36)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cmbListaRoles, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addGroup(jPanel6Layout.createSequentialGroup()
                                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel1)
                                            .addGroup(jPanel6Layout.createSequentialGroup()
                                                .addGap(47, 47, 47)
                                                .addComponent(Aceptar5)))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(txtPrecioUnitarioBase, javax.swing.GroupLayout.PREFERRED_SIZE, 244, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                                                .addComponent(Cancelar)
                                                .addGap(51, 51, 51)))))
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel6Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel32)
                .addGap(130, 130, 130))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel31)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel32, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel33)
                    .addComponent(cmbMateriales, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel34)
                    .addComponent(txtCodigo_material, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel35)
                    .addComponent(txtNombre_material, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel36)
                    .addComponent(cmbListaRoles, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel37, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbTipo_material, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtPorcentaje_iva, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel38))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtPrecioUnitarioBase, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Aceptar5)
                    .addComponent(Cancelar))
                .addContainerGap(12, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Aceptar5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Aceptar5ActionPerformed
        try {
            ItemComboBox itemSeleccionado = (ItemComboBox) this.cmbListaRoles.getSelectedItem();
            if (itemSeleccionado != null) {
                this.objMaterial.setId(itemSeleccionado.getId());
            }

            ItemComboBox tipoSeleccionado = (ItemComboBox) this.cmbTipo_material.getSelectedItem();
            if (tipoSeleccionado == null) {
                JOptionPane.showMessageDialog(this, "Por favor, seleccione un tipo de material.", "Validación", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int iva = Integer.parseInt(this.txtPorcentaje_iva.getText().trim());
            int precio = Integer.parseInt(this.txtPrecioUnitarioBase.getText().trim());

            String codigo = this.txtCodigo_material.getText().trim();
            String nombre = this.txtNombre_material.getText().trim();
            String unidad = this.cmbMateriales.getText().trim();
            String tipo = tipoSeleccionado.getCodigo();

            if (codigo.isEmpty() || nombre.isEmpty() || unidad.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Código, nombre y unidad de medida son obligatorios.", "Validación", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            this.objMaterial.setCodigo_material(codigo);
            this.objMaterial.setNombre_material(nombre);
            this.objMaterial.setUnidad_medida(unidad);
            this.objMaterial.setTipo_material(tipo);
            this.objMaterial.setPorcentaje_iva(iva);
            this.objMaterial.setPrecioUnitarioBase(precio);

            this.dispose();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Error: '% IVA' y 'Precio Unitario' deben ser números enteros.", "Error de validación", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error inesperado: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_Aceptar5ActionPerformed

    private void CancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CancelarActionPerformed
        this.dispose();
    }//GEN-LAST:event_CancelarActionPerformed

    private void txtCodigo_materialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCodigo_materialActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCodigo_materialActionPerformed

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
                FrmDiagAdministrarMaterialesModificar dialog = new FrmDiagAdministrarMaterialesModificar(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton Aceptar5;
    private javax.swing.JButton Cancelar;
    private javax.swing.JComboBox<ItemComboBox> cmbListaRoles;
    private javax.swing.JTextField cmbMateriales;
    private javax.swing.JComboBox<ItemComboBox> cmbTipo_material;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel31;
    private javax.swing.JLabel jLabel32;
    private javax.swing.JLabel jLabel33;
    private javax.swing.JLabel jLabel34;
    private javax.swing.JLabel jLabel35;
    private javax.swing.JLabel jLabel36;
    private javax.swing.JLabel jLabel37;
    private javax.swing.JLabel jLabel38;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JTextField txtCodigo_material;
    private javax.swing.JTextField txtNombre_material;
    private javax.swing.JTextField txtPorcentaje_iva;
    private javax.swing.JTextField txtPrecioUnitarioBase;
    // End of variables declaration//GEN-END:variables
}
