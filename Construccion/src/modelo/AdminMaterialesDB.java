package modelo;

import dao.CRUD;
import dao.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdminMaterialesDB extends Conexion implements CRUD {

    @Override
    public Object insertar(Object obj) {
        Connection conex = abrirConexion();
        Materiales objMaterial = (Materiales) obj;
        
        try {
            String sql = "INSERT INTO materiales(codigo_material, nombre_material, unidad_medida, tipo_material, porcentaje_iva, precioUnitarioBase) VALUES(?,?,?,?,?,?)";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
                preparedStatement.setString(1, objMaterial.getCodigo_material());
                preparedStatement.setString(2, objMaterial.getNombre_material());
                preparedStatement.setString(3, objMaterial.getUnidad_medida());
                preparedStatement.setString(4, objMaterial.getTipo_material());
                preparedStatement.setInt(5, objMaterial.getPorcentaje_iva());
                preparedStatement.setInt(6, objMaterial.getPrecioUnitarioBase());
                preparedStatement.execute();
                
                ResultSet rs = preparedStatement.getGeneratedKeys();
                while (rs.next()) {
                    objMaterial.setId(rs.getInt(1));
                }
            }
            System.out.println("La inserción del material fue exitosa.");
        } catch (Exception e) {
            System.out.println("Error al insertar el material: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return objMaterial;
    }

    @Override
    public boolean actualizar(Object obj) {
        Materiales objMaterial = (Materiales) obj;
        boolean flag = false;
        Connection conex = abrirConexion();
        
        try {
            String sql = "UPDATE materiales SET codigo_material=?, nombre_material=?, unidad_medida=?, tipo_material=?, porcentaje_iva=?, precioUnitarioBase=? WHERE id=?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setString(1, objMaterial.getCodigo_material());
                preparedStatement.setString(2, objMaterial.getNombre_material());
                preparedStatement.setString(3, objMaterial.getUnidad_medida());
                preparedStatement.setString(4, objMaterial.getTipo_material());
                preparedStatement.setInt(5, objMaterial.getPorcentaje_iva());
                preparedStatement.setInt(6, objMaterial.getPrecioUnitarioBase());
                preparedStatement.setInt(7, objMaterial.getId());
                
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
        Materiales objMaterial = (Materiales) obj;
        boolean flag = false;
        Connection conex = abrirConexion();
        
        try {
            String sql = "DELETE FROM materiales WHERE id=?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setInt(1, objMaterial.getId());
                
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
        Materiales objMaterial;
        
        try {
            String sql = "SELECT * FROM materiales ORDER BY nombre_material ASC";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    objMaterial = new Materiales();
                    objMaterial.setId(resultSet.getInt("id"));
                    objMaterial.setCodigo_material(resultSet.getString("codigo_material"));
                    objMaterial.setNombre_material(resultSet.getString("nombre_material"));
                    objMaterial.setUnidad_medida(resultSet.getString("unidad_medida"));
                    objMaterial.setTipo_material(resultSet.getString("tipo_material"));
                    objMaterial.setPorcentaje_iva(resultSet.getInt("porcentaje_iva"));
                    objMaterial.setPrecioUnitarioBase(resultSet.getInt("precioUnitarioBase"));
                    
                    rowsQuery.add(objMaterial);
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
        Materiales objMaterial = (Materiales) obj;
        
        try {
            String sql = "SELECT * FROM materiales WHERE id = ?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setInt(1, objMaterial.getId());
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    objMaterial.setCodigo_material(resultSet.getString("codigo_material"));
                    objMaterial.setNombre_material(resultSet.getString("nombre_material"));
                    objMaterial.setUnidad_medida(resultSet.getString("unidad_medida"));
                    objMaterial.setTipo_material(resultSet.getString("tipo_material"));
                    objMaterial.setPorcentaje_iva(resultSet.getInt("porcentaje_iva"));
                    objMaterial.setPrecioUnitarioBase(resultSet.getInt("precioUnitarioBase"));
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error en la adquisición de datos: " + ex.getMessage());
        } finally {
            cerrarConexion();
        }
        return objMaterial;
    }
}