package vista;

import java.util.HashMap;
import java.util.Map;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import modelo.AdminEtapasDB;
import modelo.AdminMaterialesDB;
import modelo.AdminMaterialesetapaDB;
import modelo.Etapas;
import modelo.ItemComboBox;
import modelo.Materiales;
import modelo.Materiales_etapa;

public class FrmDiagAdministrarMateriales_etapaModificar extends javax.swing.JDialog {
    Materiales_etapa objMatEta;
    private boolean cargandoDatos = false;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmDiagAdministrarMateriales_etapaModificar.class.getName());

    public FrmDiagAdministrarMateriales_etapaModificar(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocationRelativeTo(null);
        this.objMatEta = new Materiales_etapa();
        inicializarFormulario();
    }
    
    public FrmDiagAdministrarMateriales_etapaModificar(java.awt.Frame parent, boolean modal, Materiales_etapa objMatEta) {
        super(parent, modal);
        initComponents();
        this.setLocationRelativeTo(null);
        this.objMatEta = (objMatEta != null) ? objMatEta : new Materiales_etapa();
        inicializarFormulario();
    }

    private void inicializarFormulario() {
        cargarEtapas();
        cargarMateriales();
        cargarMaterialesEtapa();

        cmbMaterialesEtapas.addActionListener(this::cmbMaterialesEtapasActionPerformed);
        cmbMaterial.addActionListener(this::cmbMaterialActionPerformed);

        if (cmbMaterialesEtapas.getItemCount() > 0) {
            cmbMaterialesEtapasActionPerformed(null);
        }
    }

    private void cargarEtapas() {
        AdminEtapasDB objEtaDB = new AdminEtapasDB();
        this.cmbEtapa.setModel(new DefaultComboBoxModel<>());

        for (Object obj : objEtaDB.listarTodo()) {
            Etapas eta = (Etapas) obj;
            if (eta.getNombre_etapa() == null || eta.getNombre_etapa().trim().isEmpty()) {
                continue;
            }

            ItemComboBox item = new ItemComboBox();
            item.setId(eta.getId());
            item.setItem(eta.getId() + " - " + eta.getNombre_etapa());

            this.cmbEtapa.addItem(item);
        }
    }

    private void cargarMateriales() {
        AdminMaterialesDB objMatDB = new AdminMaterialesDB();
        this.cmbMaterial.setModel(new DefaultComboBoxModel<>());

        for (Object obj : objMatDB.listarTodo()) {
            Materiales mat = (Materiales) obj;
            if (mat.getNombre_material() == null || mat.getNombre_material().trim().isEmpty()) {
                continue;
            }

            ItemComboBox item = new ItemComboBox();
            item.setId(mat.getId());
            String cod = (mat.getCodigo_material() != null) ? mat.getCodigo_material().trim() : "";
            item.setItem(cod.isEmpty() ? mat.getNombre_material() : cod + " - " + mat.getNombre_material());

            this.cmbMaterial.addItem(item);
        }

        if (this.cmbMaterial.getItemCount() > 0) {
            this.cmbMaterial.setSelectedIndex(0);
        }
    }

    private void seleccionarEnCombo(javax.swing.JComboBox<ItemComboBox> combo, int idBuscado) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            ItemComboBox item = combo.getItemAt(i);
            if (item != null && item.getId() == idBuscado) {
                combo.setSelectedIndex(i);
                return;
            }
        }
        if (combo.getItemCount() > 0) {
            combo.setSelectedIndex(0);
        }
    }

    private void cargarMaterialesEtapa() {
        AdminMaterialesDB objMatDB = new AdminMaterialesDB();
        Map<Integer, String> nombresMateriales = new HashMap<>();
        for (Object obj : objMatDB.listarTodo()) {
            Materiales mat = (Materiales) obj;
            nombresMateriales.put(mat.getId(), mat.getNombre_material());
        }

        AdminMaterialesetapaDB objMatEtaDB = new AdminMaterialesetapaDB();
        cmbMaterialesEtapas.setModel(new DefaultComboBoxModel<>());

        for (Object obj : objMatEtaDB.listarTodo()) {
            Materiales_etapa me = (Materiales_etapa) obj;
            String nombreMat = nombresMateriales.getOrDefault(me.getMateriales_id(), "Material ID: " + me.getMateriales_id());

            ItemComboBox item = new ItemComboBox();
            item.setId(me.getId());
            item.setItem(me.getId() + " - " + nombreMat + " (Cant: " + me.getCantidad() + ")");

            cmbMaterialesEtapas.addItem(item);

            if (this.objMatEta != null && me.getId() == this.objMatEta.getId()) {
                cmbMaterialesEtapas.setSelectedItem(item);
            }
        }
    }

    private void cmbMaterialesEtapasActionPerformed(java.awt.event.ActionEvent evt) {
        ItemComboBox itemSeleccionado = (ItemComboBox) this.cmbMaterialesEtapas.getSelectedItem();
        if (itemSeleccionado != null) {
            this.cargandoDatos = true;
            try {
                AdminMaterialesetapaDB objMatEtaDB = new AdminMaterialesetapaDB();
                Materiales_etapa aux = new Materiales_etapa();
                aux.setId(itemSeleccionado.getId());
                aux = (Materiales_etapa) objMatEtaDB.listarUno(aux);

                if (aux != null) {
                    this.objMatEta.setId(aux.getId());
                    this.objMatEta.setMateriales_id(aux.getMateriales_id());
                    this.objMatEta.setEtapa_id(aux.getEtapa_id());

                    seleccionarEnCombo(this.cmbEtapa, aux.getEtapa_id());
                    seleccionarEnCombo(this.cmbMaterial, aux.getMateriales_id());

                    this.txtCantidad.setText(String.valueOf(aux.getCantidad()));
                    this.txtPrecio_unitario.setText(String.valueOf(aux.getPrecio_unitario()));
                    this.txtUnidad_medida.setText(String.valueOf(aux.getPorcentaje_iva()));
                }
            } finally {
                this.cargandoDatos = false;
            }
        }
    }

    private void cmbMaterialActionPerformed(java.awt.event.ActionEvent evt) {
        if (this.cargandoDatos) {
            return;
        }
        ItemComboBox matSeleccionado = (ItemComboBox) this.cmbMaterial.getSelectedItem();
        if (matSeleccionado != null) {
            AdminMaterialesDB objMatDB = new AdminMaterialesDB();
            Materiales aux = new Materiales();
            aux.setId(matSeleccionado.getId());
            aux = (Materiales) objMatDB.listarUno(aux);

            if (aux != null) {
                this.txtPrecio_unitario.setText(String.valueOf(aux.getPrecioUnitarioBase()));
                this.txtUnidad_medida.setText(String.valueOf(aux.getPorcentaje_iva()));
            }
        }
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel8 = new javax.swing.JPanel();
        jLabel43 = new javax.swing.JLabel();
        jLabel44 = new javax.swing.JLabel();
        jLabel45 = new javax.swing.JLabel();
        jLabel46 = new javax.swing.JLabel();
        jLabel47 = new javax.swing.JLabel();
        jLabel48 = new javax.swing.JLabel();
        Aceptar7 = new javax.swing.JButton();
        Cancelar = new javax.swing.JButton();
        txtCantidad = new javax.swing.JTextField();
        txtPrecio_unitario = new javax.swing.JTextField();
        txtUnidad_medida = new javax.swing.JTextField();
        cmbMaterialesEtapas = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        cmbEtapa = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        cmbMaterial = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel8.setBackground(new java.awt.Color(51, 51, 51));

        jLabel43.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel43.setForeground(new java.awt.Color(255, 255, 255));
        jLabel43.setText("Acerca de Proyecto Construccion");

        jLabel44.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel44.setForeground(new java.awt.Color(255, 255, 255));
        jLabel44.setText("Modificar Materiales Etapas");

        jLabel45.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel45.setForeground(new java.awt.Color(255, 255, 255));
        jLabel45.setText("Id:");

        jLabel46.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel46.setForeground(new java.awt.Color(255, 255, 255));
        jLabel46.setText("Cantidad:");

        jLabel47.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel47.setForeground(new java.awt.Color(255, 255, 255));
        jLabel47.setText("Precio unitario:");

        jLabel48.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel48.setForeground(new java.awt.Color(255, 255, 255));
        jLabel48.setText("Porcentaje iva:");

        Aceptar7.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        Aceptar7.setText("Aceptar");
        Aceptar7.addActionListener(this::Aceptar7ActionPerformed);

        Cancelar.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        Cancelar.setText("Cancelar");
        Cancelar.addActionListener(this::CancelarActionPerformed);

        txtCantidad.addActionListener(this::txtCantidadActionPerformed);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Etapa:");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Material:");

        cmbMaterial.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        javax.swing.GroupLayout jPanel8Layout = new javax.swing.GroupLayout(jPanel8);
        jPanel8.setLayout(jPanel8Layout);
        jPanel8Layout.setHorizontalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGap(78, 78, 78)
                        .addComponent(jLabel43))
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGap(98, 98, 98)
                        .addComponent(jLabel44))
                    .addGroup(jPanel8Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addComponent(jLabel48)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtUnidad_medida))
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addComponent(jLabel47)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtPrecio_unitario))
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addComponent(jLabel46)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(txtCantidad))
                            .addGroup(jPanel8Layout.createSequentialGroup()
                                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(jPanel8Layout.createSequentialGroup()
                                        .addComponent(jLabel1)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cmbEtapa, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addGroup(jPanel8Layout.createSequentialGroup()
                                        .addComponent(jLabel45)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cmbMaterialesEtapas, javax.swing.GroupLayout.PREFERRED_SIZE, 381, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addGroup(jPanel8Layout.createSequentialGroup()
                                        .addComponent(jLabel2)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(cmbMaterial, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                                .addGap(0, 0, Short.MAX_VALUE)))))
                .addContainerGap())
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(71, 71, 71)
                .addComponent(Aceptar7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(Cancelar)
                .addGap(72, 72, 72))
        );
        jPanel8Layout.setVerticalGroup(
            jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel8Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addComponent(jLabel43)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel44, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel45)
                    .addComponent(cmbMaterialesEtapas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel46, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txtCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel47)
                    .addComponent(txtPrecio_unitario, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel48)
                    .addComponent(txtUnidad_medida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(cmbEtapa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(cmbMaterial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Aceptar7)
                    .addComponent(Cancelar))
                .addContainerGap(28, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Aceptar7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Aceptar7ActionPerformed
        try {
            ItemComboBox itemSeleccionado = (ItemComboBox) this.cmbMaterialesEtapas.getSelectedItem();
            ItemComboBox etapaSeleccionada = (ItemComboBox) this.cmbEtapa.getSelectedItem();
            ItemComboBox materialSeleccionado = (ItemComboBox) this.cmbMaterial.getSelectedItem();

            if (itemSeleccionado == null || etapaSeleccionada == null || materialSeleccionado == null) {
                JOptionPane.showMessageDialog(this, "Por favor, seleccione un registro, una etapa y un material válidos.", "Selección requerida", JOptionPane.WARNING_MESSAGE);
                return;
            }

            int cantidad = Integer.parseInt(this.txtCantidad.getText().trim());
            int precio = Integer.parseInt(this.txtPrecio_unitario.getText().trim());
            int iva = Integer.parseInt(this.txtUnidad_medida.getText().trim());

            if (cantidad <= 0 || precio < 0 || iva < 0) {
                JOptionPane.showMessageDialog(this, "La cantidad debe ser mayor a cero y los valores no pueden ser negativos.", "Validación", JOptionPane.WARNING_MESSAGE);
                return;
            }

            long subtotal = (long) cantidad * precio;
            long montoIva = Math.round((subtotal * iva) / 100.0);
            long total = subtotal + montoIva;

            this.objMatEta.setId(itemSeleccionado.getId());
            this.objMatEta.setEtapa_id(etapaSeleccionada.getId());
            this.objMatEta.setMateriales_id(materialSeleccionado.getId());
            this.objMatEta.setCantidad(cantidad);
            this.objMatEta.setPrecio_unitario(precio);
            this.objMatEta.setPorcentaje_iva(iva);
            this.objMatEta.setSubtotal_sin_iva(subtotal);
            this.objMatEta.setMonto_iva(montoIva);
            this.objMatEta.setTotal_con_iva(total);

            this.dispose();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Error: Todos los campos numéricos deben contener valores enteros válidos.", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error inesperado: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_Aceptar7ActionPerformed

    private void CancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CancelarActionPerformed
        this.dispose();
    }//GEN-LAST:event_CancelarActionPerformed

    private void txtCantidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCantidadActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCantidadActionPerformed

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
                FrmDiagAdministrarMateriales_etapaModificar dialog = new FrmDiagAdministrarMateriales_etapaModificar(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton Aceptar7;
    private javax.swing.JButton Cancelar;
    private javax.swing.JComboBox<ItemComboBox> cmbEtapa;
    private javax.swing.JComboBox<ItemComboBox> cmbMaterial;
    private javax.swing.JComboBox<ItemComboBox> cmbMaterialesEtapas;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel43;
    private javax.swing.JLabel jLabel44;
    private javax.swing.JLabel jLabel45;
    private javax.swing.JLabel jLabel46;
    private javax.swing.JLabel jLabel47;
    private javax.swing.JLabel jLabel48;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JTextField txtPrecio_unitario;
    private javax.swing.JTextField txtUnidad_medida;
    // End of variables declaration//GEN-END:variables
}