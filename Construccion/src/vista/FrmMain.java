package vista;
import javax.swing.JOptionPane;
import modelo.AdminRolDB;
import modelo.ItemComboBox;
import modelo.Rol;
public class FrmMain extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(FrmMain.class.getName());

    public FrmMain() {
        initComponents();
        this.setLocationRelativeTo(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenu2 = new javax.swing.JMenu();
        jMenuBar2 = new javax.swing.JMenuBar();
        jMenu3 = new javax.swing.JMenu();
        jMenu4 = new javax.swing.JMenu();
        jSlider1 = new javax.swing.JSlider();
        panelFondo1 = new javax.swing.JPanel();
        panelFondo3 = new vista.PanelFondo();
        jLabel2 = new javax.swing.JLabel();
        Barramenu = new javax.swing.JMenuBar();
        Archivo = new javax.swing.JMenu();
        Salir = new javax.swing.JMenuItem();
        Administracion = new javax.swing.JMenu();
        AdministrarClientes = new javax.swing.JMenuItem();
        AdministrarContratistas = new javax.swing.JMenuItem();
        AdministrarEdificios = new javax.swing.JMenuItem();
        AdministrarEtapas = new javax.swing.JMenuItem();
        AdministrarMateriales = new javax.swing.JMenuItem();
        AdministrarMaterialesEtapa = new javax.swing.JMenuItem();
        AdministrarTrabajador = new javax.swing.JMenuItem();
        Ayuda = new javax.swing.JMenu();
        Acercade = new javax.swing.JMenuItem();
        Reporte = new javax.swing.JMenu();
        Reportes = new javax.swing.JMenuItem();

        jMenu1.setText("File");
        jMenuBar1.add(jMenu1);

        jMenu2.setText("Edit");
        jMenuBar1.add(jMenu2);

        jMenu3.setText("File");
        jMenuBar2.add(jMenu3);

        jMenu4.setText("Edit");
        jMenuBar2.add(jMenu4);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        panelFondo1.setLayout(new java.awt.BorderLayout());

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setText("Construccion");

        javax.swing.GroupLayout panelFondo3Layout = new javax.swing.GroupLayout(panelFondo3);
        panelFondo3.setLayout(panelFondo3Layout);
        panelFondo3Layout.setHorizontalGroup(
            panelFondo3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFondo3Layout.createSequentialGroup()
                .addGap(249, 249, 249)
                .addComponent(jLabel2)
                .addContainerGap(252, Short.MAX_VALUE))
        );
        panelFondo3Layout.setVerticalGroup(
            panelFondo3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFondo3Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabel2)
                .addContainerGap(297, Short.MAX_VALUE))
        );

        panelFondo1.add(panelFondo3, java.awt.BorderLayout.CENTER);

        getContentPane().add(panelFondo1, java.awt.BorderLayout.CENTER);

        Archivo.setText("Archivo");

        Salir.setText("Salir");
        Salir.addActionListener(this::SalirActionPerformed);
        Archivo.add(Salir);

        Barramenu.add(Archivo);

        Administracion.setText("Administracion");

        AdministrarClientes.setText("Administrar clientes");
        AdministrarClientes.addActionListener(this::AdministrarClientesActionPerformed);
        Administracion.add(AdministrarClientes);

        AdministrarContratistas.setText("Administrar contratistas");
        AdministrarContratistas.addActionListener(this::AdministrarContratistasActionPerformed);
        Administracion.add(AdministrarContratistas);

        AdministrarEdificios.setText("Administrar edificios");
        AdministrarEdificios.addActionListener(this::AdministrarEdificiosActionPerformed);
        Administracion.add(AdministrarEdificios);

        AdministrarEtapas.setText("Administrar etapas");
        AdministrarEtapas.addActionListener(this::AdministrarEtapasActionPerformed);
        Administracion.add(AdministrarEtapas);

        AdministrarMateriales.setText("Administrar materiales");
        AdministrarMateriales.addActionListener(this::AdministrarMaterialesActionPerformed);
        Administracion.add(AdministrarMateriales);

        AdministrarMaterialesEtapa.setText("Administrar materiales atapa");
        AdministrarMaterialesEtapa.addActionListener(this::AdministrarMaterialesEtapaActionPerformed);
        Administracion.add(AdministrarMaterialesEtapa);

        AdministrarTrabajador.setText("Administrar trabajador");
        AdministrarTrabajador.addActionListener(this::AdministrarTrabajadorActionPerformed);
        Administracion.add(AdministrarTrabajador);

        Barramenu.add(Administracion);

        Ayuda.setText("Ayuda");

        Acercade.setText("Acerca de");
        Acercade.addActionListener(this::AcercadeActionPerformed);
        Ayuda.add(Acercade);

        Barramenu.add(Ayuda);

        Reporte.setText("Reporte");

        Reportes.setText("Generar Reportes");
        Reportes.addActionListener(this::ReportesActionPerformed);
        Reporte.add(Reportes);

        Barramenu.add(Reporte);

        setJMenuBar(Barramenu);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void AcercadeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AcercadeActionPerformed
        FrmDiagAcercade FDAcercade = new FrmDiagAcercade(this,true);
        
        FDAcercade.setVisible(true);
        FDAcercade.setLocationRelativeTo(this);
    }//GEN-LAST:event_AcercadeActionPerformed

    private void SalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_SalirActionPerformed
        //this.dispose(); //cierre de ventana actual
        System.exit(0);
    }//GEN-LAST:event_SalirActionPerformed

    private void AdministrarClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AdministrarClientesActionPerformed
        FrmDiagAdministrarClientes FDAdminClientes = new FrmDiagAdministrarClientes(this,true);
        FDAdminClientes.setVisible(true);
        FDAdminClientes.setLocationRelativeTo(null);
    }//GEN-LAST:event_AdministrarClientesActionPerformed

    private void ReportesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ReportesActionPerformed
        FrmDiagReporte objFDReportes = new FrmDiagReporte(this,true);
        objFDReportes.setVisible(true);
    }//GEN-LAST:event_ReportesActionPerformed

    private void AdministrarMaterialesEtapaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AdministrarMaterialesEtapaActionPerformed
        FrmDiagAdministrarMateriales_etapa FDAdminMaterialesEtapa = new FrmDiagAdministrarMateriales_etapa(this,true);
        FDAdminMaterialesEtapa.setVisible(true);
        FDAdminMaterialesEtapa.setLocationRelativeTo(null);
    }//GEN-LAST:event_AdministrarMaterialesEtapaActionPerformed

    private void AdministrarContratistasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AdministrarContratistasActionPerformed
        FrmDiagAdministrarContratista FDAdminContratista = new FrmDiagAdministrarContratista(this,true);
        FDAdminContratista.setVisible(true);
        FDAdminContratista.setLocationRelativeTo(null);
    }//GEN-LAST:event_AdministrarContratistasActionPerformed

    private void AdministrarEdificiosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AdministrarEdificiosActionPerformed
        FrmDiagAdministrarEdificio FDAdminEdificio = new FrmDiagAdministrarEdificio(this,true);
        FDAdminEdificio.setVisible(true);
        FDAdminEdificio.setLocationRelativeTo(null);
    }//GEN-LAST:event_AdministrarEdificiosActionPerformed

    private void AdministrarEtapasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AdministrarEtapasActionPerformed
        FrmDiagAdministrarEtapas FDAdminEtapas = new FrmDiagAdministrarEtapas(this,true);
        FDAdminEtapas.setVisible(true);
        FDAdminEtapas.setLocationRelativeTo(null);
    }//GEN-LAST:event_AdministrarEtapasActionPerformed

    private void AdministrarMaterialesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AdministrarMaterialesActionPerformed
        FrmDiagAdministrarMateriales FDAdminMateriales = new FrmDiagAdministrarMateriales(this,true);
        FDAdminMateriales.setVisible(true);
        FDAdminMateriales.setLocationRelativeTo(null);
    }//GEN-LAST:event_AdministrarMaterialesActionPerformed

    private void AdministrarTrabajadorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_AdministrarTrabajadorActionPerformed
        FrmDiagAdministrarTrabajador FDAdmintrabajador = new FrmDiagAdministrarTrabajador(this,true);
        FDAdmintrabajador.setVisible(true);
        FDAdmintrabajador.setLocationRelativeTo(null);
    }//GEN-LAST:event_AdministrarTrabajadorActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem Acercade;
    private javax.swing.JMenu Administracion;
    private javax.swing.JMenuItem AdministrarClientes;
    private javax.swing.JMenuItem AdministrarContratistas;
    private javax.swing.JMenuItem AdministrarEdificios;
    private javax.swing.JMenuItem AdministrarEtapas;
    private javax.swing.JMenuItem AdministrarMateriales;
    private javax.swing.JMenuItem AdministrarMaterialesEtapa;
    private javax.swing.JMenuItem AdministrarTrabajador;
    private javax.swing.JMenu Archivo;
    private javax.swing.JMenu Ayuda;
    private javax.swing.JMenuBar Barramenu;
    private javax.swing.JMenu Reporte;
    private javax.swing.JMenuItem Reportes;
    private javax.swing.JMenuItem Salir;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenu jMenu4;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuBar jMenuBar2;
    private javax.swing.JSlider jSlider1;
    private javax.swing.JPanel panelFondo1;
    private vista.PanelFondo panelFondo3;
    // End of variables declaration//GEN-END:variables
}