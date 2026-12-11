package vista;

import java.text.SimpleDateFormat;
import java.util.Date;
import modelo.Etapas;
import modelo.AdminEtapasDB;
import modelo.ItemComboBox;
import javax.swing.JOptionPane;
import java.text.ParseException;

public class FrmDiagAdministrarEtapasModificar extends javax.swing.JDialog {
    
    Etapas objEtapas;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmDiagAdministrarEtapasModificar.class.getName());

    public FrmDiagAdministrarEtapasModificar(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        this.setLocationRelativeTo(null);
        this.objEtapas = new Etapas();
        configurarFechas();
        
        cargarEtapas();
        cmbEtapas.addActionListener(this::cmbEtapasActionPerformed);
        cmbEtapasActionPerformed(null);
    }
        
    public FrmDiagAdministrarEtapasModificar(java.awt.Frame parent, boolean modal, Etapas objEtapas) {
        super(parent, modal);
        initComponents();
        this.setLocationRelativeTo(null);
        this.objEtapas = objEtapas;
        configurarFechas();
        cargarEtapas();

        cargarDatosEnFormulario(objEtapas);

        cmbEtapas.addActionListener(this::cmbEtapasActionPerformed);
    }
    
    private void configurarFechas() {
        jDateChooser1.setDateFormatString("yyyy-MM-dd");
        jDateChooser2.setDateFormatString("yyyy-MM-dd");
    }
    
    private void cargarDatosEnFormulario(Etapas etapa) {
        if (etapa == null) return;

        this.txtNombre_etapa.setText(etapa.getNombre_etapa());
        this.txtCostoManoDeObra.setText(String.valueOf(etapa.getCostoManoDeObra()));
        this.txtMateriales_etapa.setText(String.valueOf(etapa.getMateriales_etapa()));

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        try {
            if (etapa.getFecha_inicio() != null && !etapa.getFecha_inicio().isEmpty()) {
                jDateChooser1.setDate(sdf.parse(etapa.getFecha_inicio()));
            } else {
                jDateChooser1.setDate(null);
            }
            if (etapa.getFecha_fin() != null && !etapa.getFecha_fin().isEmpty()) {
                jDateChooser2.setDate(sdf.parse(etapa.getFecha_fin()));
            } else {
                jDateChooser2.setDate(null);
            }
        } catch (ParseException ex) {
            logger.log(java.util.logging.Level.WARNING, "Error al parsear fechas de la etapa", ex);
        }
    }

    private void cargarEtapas() {
        AdminEtapasDB objEtaDB = new AdminEtapasDB();
        cmbEtapas.removeAllItems();

        for (Object obj : objEtaDB.listarTodo()) {
            Etapas eta = (Etapas) obj;

            ItemComboBox item = new ItemComboBox();
            item.setId(eta.getId()); 
            item.setItem(eta.getId() + " - " + eta.getNombre_etapa());

            cmbEtapas.addItem(item);

            if (this.objEtapas != null && eta.getId() == this.objEtapas.getId()) {
                cmbEtapas.setSelectedItem(item);
            }
        }
    }

    private void cmbEtapasActionPerformed(java.awt.event.ActionEvent evt) {
        ItemComboBox itemSeleccionado = (ItemComboBox) this.cmbEtapas.getSelectedItem();
        if (itemSeleccionado != null) {
            AdminEtapasDB objEtaDB = new AdminEtapasDB();
            Etapas aux = new Etapas();
            aux.setId(itemSeleccionado.getId());
            aux = (Etapas) objEtaDB.listarUno(aux);

            if (aux != null) {
                this.objEtapas.setId(aux.getId());
                this.objEtapas.setNombre_etapa(aux.getNombre_etapa());
                this.objEtapas.setFecha_inicio(aux.getFecha_inicio());
                this.objEtapas.setFecha_fin(aux.getFecha_fin());
                this.objEtapas.setCostoManoDeObra(aux.getCostoManoDeObra());
                this.objEtapas.setMateriales_etapa(aux.getMateriales_etapa());

                cargarDatosEnFormulario(aux);
            }
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel4 = new javax.swing.JPanel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jLabel21 = new javax.swing.JLabel();
        jLabel23 = new javax.swing.JLabel();
        jLabel24 = new javax.swing.JLabel();
        Aceptar3 = new javax.swing.JButton();
        Cancelar = new javax.swing.JButton();
        txtNombre_etapa = new javax.swing.JTextField();
        jLabel26 = new javax.swing.JLabel();
        txtCostoManoDeObra = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        txtMateriales_etapa = new javax.swing.JTextField();
        cmbEtapas = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jDateChooser1 = new com.toedter.calendar.JDateChooser();
        jDateChooser2 = new com.toedter.calendar.JDateChooser();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jPanel4.setBackground(new java.awt.Color(51, 51, 51));

        jLabel19.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel19.setForeground(new java.awt.Color(255, 255, 255));
        jLabel19.setText("Acerca de Proyecto Construccion");

        jLabel20.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel20.setForeground(new java.awt.Color(255, 255, 255));
        jLabel20.setText("Modificar Etapas");

        jLabel21.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel21.setForeground(new java.awt.Color(255, 255, 255));
        jLabel21.setText("Id:");

        jLabel23.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel23.setForeground(new java.awt.Color(255, 255, 255));
        jLabel23.setText("Nombre etapa:");

        jLabel24.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel24.setForeground(new java.awt.Color(255, 255, 255));
        jLabel24.setText("Fecha inicio:");

        Aceptar3.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        Aceptar3.setText("Aceptar");
        Aceptar3.addActionListener(this::Aceptar3ActionPerformed);

        Cancelar.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        Cancelar.setText("Cancelar");
        Cancelar.addActionListener(this::CancelarActionPerformed);

        jLabel26.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel26.setForeground(new java.awt.Color(255, 255, 255));
        jLabel26.setText("Costo mano de obra:");

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Materiales etapa:");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Fecha fin:");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel20)
                .addGap(130, 130, 130))
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(78, 78, 78)
                        .addComponent(jLabel19))
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addGap(22, 22, 22)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel23)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtNombre_etapa))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel21)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(cmbEtapas, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel26)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtCostoManoDeObra, javax.swing.GroupLayout.DEFAULT_SIZE, 231, Short.MAX_VALUE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(Aceptar3)
                                    .addComponent(jLabel1))
                                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtMateriales_etapa))
                                    .addGroup(jPanel4Layout.createSequentialGroup()
                                        .addGap(82, 82, 82)
                                        .addComponent(Cancelar)
                                        .addGap(0, 0, Short.MAX_VALUE))))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jDateChooser2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(jPanel4Layout.createSequentialGroup()
                                .addComponent(jLabel24)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(jDateChooser1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))))
                .addContainerGap())
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(29, 29, 29)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel4Layout.createSequentialGroup()
                        .addComponent(jLabel19)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel20, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(23, 23, 23)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel21)
                            .addComponent(cmbEtapas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel23)
                            .addComponent(txtNombre_etapa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(jLabel24))
                    .addComponent(jDateChooser1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel2)
                    .addComponent(jDateChooser2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel26)
                    .addComponent(txtCostoManoDeObra, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(txtMateriales_etapa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(Aceptar3)
                    .addComponent(Cancelar))
                .addContainerGap(21, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Aceptar3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Aceptar3ActionPerformed
        try {
            ItemComboBox itemSeleccionado = (ItemComboBox) this.cmbEtapas.getSelectedItem();
            if (itemSeleccionado == null) {
                JOptionPane.showMessageDialog(this, "Por favor, seleccione una etapa válida.", "Selección requerida", JOptionPane.WARNING_MESSAGE);
                return;
            }

            String nombre_etapa = this.txtNombre_etapa.getText().trim();
            if (nombre_etapa.isEmpty()) {
                JOptionPane.showMessageDialog(this, "El nombre de la etapa no puede estar vacío.", "Dato requerido", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            Date fechaInicioDate = jDateChooser1.getDate();
            Date fechaFinalDate = jDateChooser2.getDate();
            
            if (fechaInicioDate == null || fechaFinalDate == null) {
                JOptionPane.showMessageDialog(this, "Por favor, seleccione la fecha de inicio y la fecha de final.", "Fecha requerida", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if (fechaFinalDate.before(fechaInicioDate)) {
                JOptionPane.showMessageDialog(this, "La fecha final no puede ser anterior a la fecha de inicio.", "Validación de fechas", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            String fecha_inicio = sdf.format(fechaInicioDate);
            String fecha_fin = sdf.format(fechaFinalDate);
            
            int costoManoDeObra = Integer.parseInt(this.txtCostoManoDeObra.getText().trim());
            int materiales_etapa = Integer.parseInt(this.txtMateriales_etapa.getText().trim());

            if (costoManoDeObra < 0 || materiales_etapa < 0) {
                JOptionPane.showMessageDialog(this, "Los costos no pueden ser negativos.", "Validación", JOptionPane.WARNING_MESSAGE);
                return;
            }

            this.objEtapas.setId(itemSeleccionado.getId());
            this.objEtapas.setNombre_etapa(nombre_etapa);
            this.objEtapas.setFecha_inicio(fecha_inicio);
            this.objEtapas.setFecha_fin(fecha_fin);
            this.objEtapas.setCostoManoDeObra(costoManoDeObra);
            this.objEtapas.setMateriales_etapa(materiales_etapa);

            this.dispose();
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Error: Costo Mano Obra y Materiales deben ser números enteros sin letras.", "Error de validación", JOptionPane.ERROR_MESSAGE);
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

        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                FrmDiagAdministrarEtapasModificar dialog = new FrmDiagAdministrarEtapasModificar(new javax.swing.JFrame(), true);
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
    private javax.swing.JComboBox<ItemComboBox> cmbEtapas;
    com.toedter.calendar.JDateChooser jDateChooser1;
    com.toedter.calendar.JDateChooser jDateChooser2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel21;
    private javax.swing.JLabel jLabel23;
    private javax.swing.JLabel jLabel24;
    private javax.swing.JLabel jLabel26;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JTextField txtCostoManoDeObra;
    private javax.swing.JTextField txtMateriales_etapa;
    private javax.swing.JTextField txtNombre_etapa;
    // End of variables declaration//GEN-END:variables
}
