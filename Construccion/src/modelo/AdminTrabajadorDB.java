package modelo;

import dao.CRUD;
import dao.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdminTrabajadorDB extends Conexion implements CRUD {

    @Override
    public Object insertar(Object obj) {
        Connection conex = abrirConexion();
        Trabajador objTrabajador = (Trabajador) obj;
        
        try {
            String sql = "INSERT INTO trabajador(numero_doc, nombreYapellidos, telefono, contratista_id) VALUES(?,?,?,?)";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
                preparedStatement.setString(1, objTrabajador.getNumero_doc());
                preparedStatement.setString(2, objTrabajador.getNombreYapellidos());
                preparedStatement.setString(3, objTrabajador.getTelefono());
                preparedStatement.setInt(4, objTrabajador.getContratista_id());
                
                preparedStatement.execute();
                
                ResultSet rs = preparedStatement.getGeneratedKeys();
                while (rs.next()) {
                    objTrabajador.setId(rs.getInt(1));
                }
            }
            System.out.println("La inserción del trabajador fue exitosa.");
        } catch (Exception e) {
            System.out.println("Error al insertar el trabajador: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return objTrabajador;
    }

    @Override
    public boolean actualizar(Object obj) {
        Trabajador objTrabajador = (Trabajador) obj;
        boolean flag = false;
        Connection conex = abrirConexion();
        
        try {
            String sql = "UPDATE trabajador SET numero_doc=?, nombreYapellidos=?, telefono=?, contratista_id=? WHERE id=?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setString(1, objTrabajador.getNumero_doc());
                preparedStatement.setString(2, objTrabajador.getNombreYapellidos());
                preparedStatement.setString(3, objTrabajador.getTelefono());
                preparedStatement.setInt(4, objTrabajador.getContratista_id());
                preparedStatement.setInt(5, objTrabajador.getId());
                
                int totalFilasafectadas = preparedStatement.executeUpdate();
                if (totalFilasafectadas > 0) {
                    flag = true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error en la actualización del trabajador: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return flag;
    }

    @Override
    public boolean eliminar(Object obj) {
        Trabajador objTrabajador = (Trabajador) obj;
        boolean flag = false;
        Connection conex = abrirConexion();
        
        try {
            String sql = "DELETE FROM trabajador WHERE id=?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setInt(1, objTrabajador.getId());
                
                int totalFilasafectadas = preparedStatement.executeUpdate();
                if (totalFilasafectadas > 0) {
                    flag = true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al eliminar el trabajador: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return flag;
    }

    @Override
    public List<Object> listarTodo() {
        List<Object> rowsQuery = new ArrayList<>();
        Connection conex = abrirConexion();
        Trabajador objTrabajador;
        
        try {
            String sql = "SELECT * FROM trabajador ORDER BY nombreYapellidos ASC";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    objTrabajador = new Trabajador();
                    objTrabajador.setId(resultSet.getInt("id"));
                    objTrabajador.setNumero_doc(resultSet.getString("numero_doc"));
                    objTrabajador.setNombreYapellidos(resultSet.getString("nombreYapellidos"));
                    objTrabajador.setTelefono(resultSet.getString("telefono"));
                    objTrabajador.setContratista_id(resultSet.getInt("contratista_id"));
                    
                    rowsQuery.add(objTrabajador);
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
        Trabajador objTrabajador = (Trabajador) obj;
        
        try {
            String sql = "SELECT * FROM trabajador WHERE id = ?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setInt(1, objTrabajador.getId());
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    objTrabajador.setNumero_doc(resultSet.getString("numero_doc"));
                    objTrabajador.setNombreYapellidos(resultSet.getString("nombreYapellidos"));
                    objTrabajador.setTelefono(resultSet.getString("telefono"));
                    objTrabajador.setContratista_id(resultSet.getInt("contratista_id"));
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error en la adquisición de datos: " + ex.getMessage());
        } finally {
            cerrarConexion();
        }
        return objTrabajador;
    }
}