package modelo;

import dao.CRUD;
import dao.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdminContratistaDB extends Conexion implements CRUD {

    @Override
    public Object insertar(Object obj) {
        Connection conex = abrirConexion();
        Contratista objContratista = (Contratista) obj;
        
        try {
            String sql = "INSERT INTO contratista(numero_doc, nombresYapellidos, telefono, direccion, email, edificio_proyecto_Codigo_proyecto) VALUES(?,?,?,?,?,?)";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
                preparedStatement.setString(1, objContratista.getNumero_doc());
                preparedStatement.setString(2, objContratista.getNombresYapellidos());
                preparedStatement.setString(3, objContratista.getTelefono());
                preparedStatement.setString(4, objContratista.getDireccion());
                preparedStatement.setString(5, objContratista.getEmail());
                preparedStatement.setString(6, objContratista.getEdificio_proyecto_Codigo_proyecto());
                preparedStatement.execute();
                
                ResultSet rs = preparedStatement.getGeneratedKeys();
                while (rs.next()) {
                    objContratista.setId(rs.getInt(1));
                }
            }
            System.out.println("La inserción del contratista fue exitosa.");
        } catch (Exception e) {
            System.out.println("Error al insertar el contratista: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return objContratista;
    }

    @Override
    public boolean actualizar(Object obj) {
        Contratista objContratista = (Contratista) obj;
        boolean flag = false;
        Connection conex = abrirConexion();
        
        try {
            String sql = "UPDATE contratista SET numero_doc=?, nombresYapellidos=?, telefono=?, direccion=?, email=?, edificio_proyecto_Codigo_proyecto=? WHERE id=?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setString(1, objContratista.getNumero_doc());
                preparedStatement.setString(2, objContratista.getNombresYapellidos());
                preparedStatement.setString(3, objContratista.getTelefono());
                preparedStatement.setString(4, objContratista.getDireccion());
                preparedStatement.setString(5, objContratista.getEmail());
                preparedStatement.setString(6, objContratista.getEdificio_proyecto_Codigo_proyecto());
                preparedStatement.setInt(7, objContratista.getId());
                
                int totalFilasafectadas = preparedStatement.executeUpdate();
                if (totalFilasafectadas > 0) {
                    flag = true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error en la actualización del contratista: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return flag;
    }

    @Override
    public boolean eliminar(Object obj) {
        Contratista objContratista = (Contratista) obj;
        boolean flag = false;
        Connection conex = abrirConexion();
        
        try {
            String sql = "DELETE FROM contratista WHERE id=?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setInt(1, objContratista.getId());
                
                int totalFilasafectadas = preparedStatement.executeUpdate();
                if (totalFilasafectadas > 0) {
                    flag = true;
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al eliminar el contratista: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return flag;
    }

    @Override
    public List<Object> listarTodo() {
        List<Object> rowsQuery = new ArrayList<>();
        Connection conex = abrirConexion();
        Contratista objContratista;
        
        try {
            String sql = "SELECT * FROM contratista ORDER BY nombresYapellidos ASC";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    objContratista = new Contratista();
                    objContratista.setId(resultSet.getInt("id"));
                    objContratista.setNumero_doc(resultSet.getString("numero_doc"));
                    objContratista.setNombresYapellidos(resultSet.getString("nombresYapellidos"));
                    objContratista.setTelefono(resultSet.getString("telefono"));
                    objContratista.setDireccion(resultSet.getString("direccion"));
                    objContratista.setEmail(resultSet.getString("email"));
                    objContratista.setEdificio_proyecto_Codigo_proyecto(resultSet.getString("edificio_proyecto_Codigo_proyecto"));
                    
                    rowsQuery.add(objContratista);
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
        Contratista objContratista = (Contratista) obj;
        
        try {
            String sql = "SELECT * FROM contratista WHERE numero_doc = ?"; 
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setString(1, objContratista.getNumero_doc()); 
                
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    objContratista.setId(resultSet.getInt("id")); 
                    objContratista.setNumero_doc(resultSet.getString("numero_doc"));
                    objContratista.setNombresYapellidos(resultSet.getString("nombresYapellidos"));
                    objContratista.setTelefono(resultSet.getString("telefono"));
                    objContratista.setDireccion(resultSet.getString("direccion"));
                    objContratista.setEmail(resultSet.getString("email"));
                    objContratista.setEdificio_proyecto_Codigo_proyecto(resultSet.getString("edificio_proyecto_Codigo_proyecto"));
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error en la adquisición de datos: " + ex.getMessage());
        } finally {
            cerrarConexion();
        }
        return objContratista;
    }
}