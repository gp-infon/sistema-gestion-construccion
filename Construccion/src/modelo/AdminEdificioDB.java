package modelo;

import dao.CRUD;
import dao.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdminEdificioDB extends Conexion implements CRUD {

    @Override
    public Object insertar(Object obj) {
        Connection conex = abrirConexion();
        Edificio objEdificio = (Edificio) obj;
        
        try {
            String sql = "INSERT INTO edificio(cliente_id, codigo_proyecto, direccion_terreno, fecha_inicio, fecha_final, numeroPisos, tipo_edificio) VALUES(?,?,?,?,?,?,?)";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setInt(1, objEdificio.getCliente_id());
                preparedStatement.setString(2, objEdificio.getCodigo_proyecto()); 
                preparedStatement.setString(3, objEdificio.getDireccion_terreno());
                preparedStatement.setString(4, objEdificio.getFecha_inicio());
                preparedStatement.setString(5, objEdificio.getFecha_final());
                preparedStatement.setInt(6, objEdificio.getNumeroPisos());
                preparedStatement.setString(7, objEdificio.getTipo_edificio());
                
                preparedStatement.execute();
            }
            System.out.println("La inserción del edificio fue exitosa.");
        } catch (Exception e) {
            System.out.println("Error al insertar el edificio: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return objEdificio;
    }

    @Override
    public boolean actualizar(Object obj) {
        Edificio objEdificio = (Edificio) obj;
        boolean flag = false;
        Connection conex = abrirConexion();
        
        try {
            String sql = "UPDATE edificio SET cliente_id=?, direccion_terreno=?, fecha_inicio=?, fecha_final=?, numeroPisos=?, tipo_edificio=? WHERE codigo_proyecto=?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setInt(1, objEdificio.getCliente_id());
                preparedStatement.setString(2, objEdificio.getDireccion_terreno());
                preparedStatement.setString(3, objEdificio.getFecha_inicio());
                preparedStatement.setString(4, objEdificio.getFecha_final());
                preparedStatement.setInt(5, objEdificio.getNumeroPisos());
                preparedStatement.setString(6, objEdificio.getTipo_edificio());
                preparedStatement.setString(7, objEdificio.getCodigo_proyecto());
                
                int totalFilasafectadas = preparedStatement.executeUpdate();
                if (totalFilasafectadas > 0) {
                    flag = true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error en la actualización del edificio: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return flag;
    }

    @Override
    public boolean eliminar(Object obj) {
        Edificio objEdificio = (Edificio) obj;
        boolean flag = false;
        Connection conex = abrirConexion();
        
        try {
            String sql = "DELETE FROM edificio WHERE codigo_proyecto=?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setString(1, objEdificio.getCodigo_proyecto());
                
                int totalFilasafectadas = preparedStatement.executeUpdate();
                if (totalFilasafectadas > 0) {
                    flag = true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al eliminar el edificio: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return flag;
    }

    @Override
    public List<Object> listarTodo() {
        List<Object> rowsQuery = new ArrayList<>();
        Connection conex = abrirConexion();
        Edificio objEdificio;
        
        try {
            String sql = "SELECT * FROM edificio ORDER BY codigo_proyecto ASC";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    objEdificio = new Edificio();
                    objEdificio.setCliente_id(resultSet.getInt("cliente_id"));
                    objEdificio.setCodigo_proyecto(resultSet.getString("codigo_proyecto"));
                    objEdificio.setDireccion_terreno(resultSet.getString("direccion_terreno"));
                    objEdificio.setFecha_inicio(resultSet.getString("fecha_inicio"));
                    objEdificio.setFecha_final(resultSet.getString("fecha_final"));
                    objEdificio.setNumeroPisos(resultSet.getInt("numeroPisos"));
                    objEdificio.setTipo_edificio(resultSet.getString("tipo_edificio"));
                    
                    rowsQuery.add(objEdificio);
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
        Edificio objEdificio = (Edificio) obj;
        
        try {
            String sql = "SELECT * FROM edificio WHERE codigo_proyecto = ?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setString(1, objEdificio.getCodigo_proyecto());
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    objEdificio.setCliente_id(resultSet.getInt("cliente_id"));
                    objEdificio.setCodigo_proyecto(resultSet.getString("codigo_proyecto"));
                    objEdificio.setDireccion_terreno(resultSet.getString("direccion_terreno"));
                    objEdificio.setFecha_inicio(resultSet.getString("fecha_inicio"));
                    objEdificio.setFecha_final(resultSet.getString("fecha_final"));
                    objEdificio.setNumeroPisos(resultSet.getInt("numeroPisos"));
                    objEdificio.setTipo_edificio(resultSet.getString("tipo_edificio"));
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error en la adquisición de datos: " + ex.getMessage());
        } finally {
            cerrarConexion();
        }
        return objEdificio;
    }
}