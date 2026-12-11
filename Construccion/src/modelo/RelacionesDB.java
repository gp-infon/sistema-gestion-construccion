package modelo;

import static dao.Conexion.abrirConexion;
import static dao.Conexion.cerrarConexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RelacionesDB {

    public List<ReporteCostosEtapa> generarReporteCostos(String codigoProyecto) {
        List<ReporteCostosEtapa> reporte = new ArrayList<>();
        Connection conex = abrirConexion();
        
        try {
            String sql = "SELECT e.nombre_etapa, " +
                         "COALESCE(SUM(CASE WHEN LOWER(TRIM(m.tipo_material)) = 'nacional' " +
                         "    THEN COALESCE(NULLIF(me.total_con_iva, 0), (me.cantidad * me.precio_unitario * (1 + me.porcentaje_iva / 100.0)), 0) " +
                         "    ELSE 0 END), 0) AS mat_nacionales, " +
                         "COALESCE(SUM(CASE WHEN LOWER(TRIM(m.tipo_material)) = 'importado' " +
                         "    THEN COALESCE(NULLIF(me.total_con_iva, 0), (me.cantidad * me.precio_unitario * (1 + me.porcentaje_iva / 100.0)), 0) " +
                         "    ELSE 0 END), 0) AS mat_importados, " +
                         "COALESCE(e.costoManoDeObra, 0) AS mano_obra " +
                         "FROM etapas e " +
                         "LEFT JOIN materiales_etapa me ON me.etapa_id = e.id " +
                         "LEFT JOIN materiales m ON me.materiales_id = m.id " +
                         "WHERE e.codigo_proyecto = ? " +
                         "GROUP BY e.id, e.nombre_etapa, e.costoManoDeObra";

            PreparedStatement pst = conex.prepareStatement(sql);
            pst.setString(1, codigoProyecto);
            ResultSet rs = pst.executeQuery();

            while (rs.next()) {
                double matNacionales = rs.getDouble("mat_nacionales");
                double matImportados = rs.getDouble("mat_importados");
                double manoObra = rs.getDouble("mano_obra");

                ReporteCostosEtapa fila = new ReporteCostosEtapa();
                fila.setNombreEtapa(rs.getString("nombre_etapa"));
                fila.setMaterialesNacionales(matNacionales);
                fila.setMaterialesImportados(matImportados);
                fila.setManoDeObra(manoObra);
                fila.setSubtotal(matNacionales + matImportados + manoObra);
                
                reporte.add(fila);
            }
            pst.close();
        } catch (SQLException ex) {
            System.out.println("Error al generar el reporte de costos: " + ex.getMessage());
        } finally {
            cerrarConexion();
        }
        return reporte;
    }

    public boolean sePuedeAcceder(String usuario, String contrasena) {
        Connection conex = abrirConexion();
        boolean flag = false;
        try {
            String sql = "SELECT id FROM cliente WHERE numero_documento = ? AND contrasena = ?";
            PreparedStatement preparedStatement = conex.prepareStatement(sql);
            preparedStatement.setString(1, usuario);
            preparedStatement.setString(2, contrasena);
            ResultSet resultSet = preparedStatement.executeQuery();
            
            while (resultSet.next()) {
                if (resultSet.getInt("id") > 0) {
                    flag = true;
                }               
            }

            preparedStatement.close();
        } catch (SQLException ex) {
            System.out.println("Error al acceder al Sistema: " + ex.getMessage());
        }

        cerrarConexion();
        return flag;
    }
}
