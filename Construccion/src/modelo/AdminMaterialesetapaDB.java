package modelo;

import dao.CRUD;
import dao.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdminMaterialesetapaDB extends Conexion implements CRUD {

    @Override
    public Object insertar(Object obj) {
        Connection conex = abrirConexion();
        Materiales_etapa objMateriales_etapa = (Materiales_etapa) obj;
        
        try {
            String sql = "INSERT INTO materiales_etapa(cantidad, precio_unitario, porcentaje_iva, materiales_id, etapa_id) VALUES(?,?,?,?,?)";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
                preparedStatement.setInt(1, objMateriales_etapa.getCantidad());
                preparedStatement.setInt(2, objMateriales_etapa.getPrecio_unitario());
                preparedStatement.setInt(3, objMateriales_etapa.getPorcentaje_iva());
                preparedStatement.setInt(4, objMateriales_etapa.getMateriales_id());
                preparedStatement.setInt(5, objMateriales_etapa.getEtapa_id());
                preparedStatement.execute();
                
                ResultSet rs = preparedStatement.getGeneratedKeys();
                while (rs.next()) {
                    objMateriales_etapa.setId(rs.getInt(1));
                }
            }
            System.out.println("La inserción del material fue exitosa.");
        } catch (Exception e) {
            System.out.println("Error al insertar el material: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return objMateriales_etapa;
    }

    @Override
    public boolean actualizar(Object obj) {
        Materiales_etapa objMateriales_etapa = (Materiales_etapa) obj;
        boolean flag = false;
        Connection conex = abrirConexion();
        
        try {
            String sql = "UPDATE materiales_etapa SET cantidad=?, precio_unitario=?, porcentaje_iva=?, materiales_id=?, etapa_id=? WHERE id=?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setInt(1, objMateriales_etapa.getCantidad());
                preparedStatement.setInt(2, objMateriales_etapa.getPrecio_unitario());
                preparedStatement.setInt(3, objMateriales_etapa.getPorcentaje_iva());
                preparedStatement.setInt(4, objMateriales_etapa.getMateriales_id());
                preparedStatement.setInt(5, objMateriales_etapa.getEtapa_id());
                preparedStatement.setInt(6, objMateriales_etapa.getId());
                
                int totalFilasafectadas = preparedStatement.executeUpdate();
                if (totalFilasafectadas > 0) {
                    flag = true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error en la actualización del material: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return flag;
    }

    @Override
    public boolean eliminar(Object obj) {
        Materiales_etapa objMateriales_etapa = (Materiales_etapa) obj;
        boolean flag = false;
        Connection conex = abrirConexion();
        
        try {
            String sql = "DELETE FROM materiales_etapa WHERE id=?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setInt(1, objMateriales_etapa.getId());
                int totalFilasafectadas = preparedStatement.executeUpdate();
                if (totalFilasafectadas > 0) {
                    flag = true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al eliminar el material: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return flag;
    }

    @Override
    public List<Object> listarTodo() {
        List<Object> rowsQuery = new ArrayList<>();
        Connection conex = abrirConexion();
        Materiales_etapa objMateriales_etapa;
        
        try {
            String sql = "SELECT * FROM materiales_etapa ORDER BY id ASC";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    objMateriales_etapa = new Materiales_etapa();
                    objMateriales_etapa.setId(resultSet.getInt("id"));
                    objMateriales_etapa.setCantidad(resultSet.getInt("cantidad"));
                    objMateriales_etapa.setPrecio_unitario(resultSet.getInt("precio_unitario"));
                    objMateriales_etapa.setPorcentaje_iva(resultSet.getInt("porcentaje_iva"));
                    objMateriales_etapa.setSubtotal_sin_iva(resultSet.getLong("subtotal_sin_iva"));
                    objMateriales_etapa.setMonto_iva(resultSet.getLong("monto_iva"));
                    objMateriales_etapa.setTotal_con_iva(resultSet.getLong("total_con_iva"));
                    objMateriales_etapa.setMateriales_id(resultSet.getInt("materiales_id"));
                    objMateriales_etapa.setEtapa_id(resultSet.getInt("etapa_id"));
                    
                    rowsQuery.add(objMateriales_etapa);
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error en la adquisición de datos: " + ex.getMessage());
        } finally {
            cerrarConexion();
        }
        return rowsQuery;
    }

    @Override
    public Object listarUno(Object obj) {
        Connection conex = abrirConexion();
        Materiales_etapa objMateriales_etapa = (Materiales_etapa) obj;
        
        try {
            String sql = "SELECT * FROM materiales_etapa WHERE id = ?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setInt(1, objMateriales_etapa.getId());
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    objMateriales_etapa.setId(resultSet.getInt("id"));
                    objMateriales_etapa.setCantidad(resultSet.getInt("cantidad"));
                    objMateriales_etapa.setPrecio_unitario(resultSet.getInt("precio_unitario"));
                    objMateriales_etapa.setPorcentaje_iva(resultSet.getInt("porcentaje_iva"));
                    objMateriales_etapa.setSubtotal_sin_iva(resultSet.getLong("subtotal_sin_iva"));
                    objMateriales_etapa.setMonto_iva(resultSet.getLong("monto_iva"));
                    objMateriales_etapa.setTotal_con_iva(resultSet.getLong("total_con_iva"));
                    objMateriales_etapa.setMateriales_id(resultSet.getInt("materiales_id"));
                    objMateriales_etapa.setEtapa_id(resultSet.getInt("etapa_id"));
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error en la adquisición de datos: " + ex.getMessage());
        } finally {
            cerrarConexion();
        }
        return objMateriales_etapa;
    }
}