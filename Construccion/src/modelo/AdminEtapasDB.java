package modelo;

import dao.CRUD;
import dao.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

    public class AdminEtapasDB extends Conexion implements CRUD {

    @Override
    public Object insertar(Object obj) {
        Connection conex = abrirConexion();
        Etapas objEtapas = (Etapas) obj;
        
        try {
            String sql = "INSERT INTO etapas(codigo_proyecto, nombre_etapa, fecha_inicio, fecha_fin, costoManoDeObra, materiales_etapa) VALUES(?,?,?,?,?,?)";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
                preparedStatement.setString(1, objEtapas.getCodigo_proyecto());
                preparedStatement.setString(2, objEtapas.getNombre_etapa());
                preparedStatement.setString(3, objEtapas.getFecha_inicio());
                preparedStatement.setString(4, objEtapas.getFecha_fin());
                preparedStatement.setInt(5, objEtapas.getCostoManoDeObra());
                preparedStatement.setInt(6, objEtapas.getMateriales_etapa());
                
                preparedStatement.execute();
                
                ResultSet rs = preparedStatement.getGeneratedKeys();
                while (rs.next()) {
                    objEtapas.setId(rs.getInt(1));
                }
            }
            System.out.println("La inserción de la etapa fue exitosa.");
        } catch (Exception e) {
            System.out.println("Error al insertar la etapa: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return objEtapas;
    }

    @Override
    public boolean actualizar(Object obj) {
        Etapas objEtapas = (Etapas) obj;
        boolean flag = false;
        Connection conex = abrirConexion();
        
        try {
            String sql = "UPDATE etapas SET codigo_proyecto=?, nombre_etapa=?, fecha_inicio=?, fecha_fin=?, costoManoDeObra=?, materiales_etapa=? WHERE id=?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setString(1, objEtapas.getCodigo_proyecto());
                preparedStatement.setString(2, objEtapas.getNombre_etapa());
                preparedStatement.setString(3, objEtapas.getFecha_inicio());
                preparedStatement.setString(4, objEtapas.getFecha_fin());
                preparedStatement.setInt(5, objEtapas.getCostoManoDeObra());
                preparedStatement.setInt(6, objEtapas.getMateriales_etapa());
                preparedStatement.setInt(7, objEtapas.getId());
                
                int totalFilasafectadas = preparedStatement.executeUpdate();
                if (totalFilasafectadas > 0) {
                    flag = true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error en la actualización de la etapa: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return flag;
    }

    @Override
    public boolean eliminar(Object obj) {
        Etapas objEtapas = (Etapas) obj;
        boolean flag = false;
        Connection conex = abrirConexion();
        
        try {
            String sql = "DELETE FROM etapas WHERE id=?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setInt(1, objEtapas.getId());
                
                int totalFilasafectadas = preparedStatement.executeUpdate();
                if (totalFilasafectadas > 0) {
                    flag = true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al eliminar la etapa: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return flag;
    }

    @Override
    public List<Object> listarTodo() {
        List<Object> rowsQuery = new ArrayList<>();
        Connection conex = abrirConexion();
        Etapas objEtapas;
        
        try {
            String sql = "SELECT * FROM etapas ORDER BY nombre_etapa ASC";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    objEtapas = new Etapas();
                    objEtapas.setId(resultSet.getInt("id"));
                    objEtapas.setCodigo_proyecto(resultSet.getString("codigo_proyecto"));
                    objEtapas.setNombre_etapa(resultSet.getString("nombre_etapa"));
                    objEtapas.setFecha_inicio(resultSet.getString("fecha_inicio"));
                    objEtapas.setFecha_fin(resultSet.getString("fecha_fin"));
                    objEtapas.setCostoManoDeObra(resultSet.getInt("costoManoDeObra"));
                    objEtapas.setMateriales_etapa(resultSet.getInt("materiales_etapa"));
                    
                    rowsQuery.add(objEtapas);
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
        Etapas objEtapas = (Etapas) obj;
        
        try {
            String sql = "SELECT * FROM etapas WHERE id = ?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setInt(1, objEtapas.getId());
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    objEtapas.setCodigo_proyecto(resultSet.getString("codigo_proyecto"));
                    objEtapas.setNombre_etapa(resultSet.getString("nombre_etapa"));
                    objEtapas.setFecha_inicio(resultSet.getString("fecha_inicio"));
                    objEtapas.setFecha_fin(resultSet.getString("fecha_fin"));
                    objEtapas.setCostoManoDeObra(resultSet.getInt("costoManoDeObra"));
                    objEtapas.setMateriales_etapa(resultSet.getInt("materiales_etapa"));
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error en la adquisición de datos: " + ex.getMessage());
        } finally {
            cerrarConexion();
        }
        return objEtapas;
    }
}