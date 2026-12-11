package modelo;

import dao.CRUD;
import dao.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AdminClienteDB extends Conexion implements CRUD {

    @Override
    public Object insertar(Object obj) {
        Connection conex = abrirConexion();
        Cliente objCliente = (Cliente) obj;
        try {
            String sql = "INSERT INTO cliente(numero_documento, nombres_apellidos, telefono, email, contrasena, rol_id) VALUES(?,?,?,?,?,?)";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)) {
                preparedStatement.setString(1, objCliente.getNumero_doc());
                preparedStatement.setString(2, objCliente.getNombresYapellidos());
                preparedStatement.setString(3, objCliente.getTelefono());
                preparedStatement.setString(4, objCliente.getEmail());
                preparedStatement.setString(5, objCliente.getContrasena());
                preparedStatement.setInt(6, objCliente.getRol_id());
                preparedStatement.execute();

                ResultSet rs = preparedStatement.getGeneratedKeys();
                while (rs.next()) {
                    objCliente.setId(rs.getInt(1));
                }
            }
            System.out.println("La inserción del Cliente fue exitosa.");
        } catch (Exception e) {
            System.out.println("Error al insertar el Cliente: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return objCliente;
    }

    @Override
    public boolean actualizar(Object obj) {
        Cliente objCliente = (Cliente) obj;
        boolean flag = false;
        Connection conex = abrirConexion();
        try {
            String sql = "UPDATE cliente SET numero_documento=?, nombres_apellidos=?, telefono=?, email=?, contrasena=?, rol_id=? WHERE id=?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setString(1, objCliente.getNumero_doc());
                preparedStatement.setString(2, objCliente.getNombresYapellidos());
                preparedStatement.setString(3, objCliente.getTelefono());
                preparedStatement.setString(4, objCliente.getEmail());
                preparedStatement.setString(5, objCliente.getContrasena());
                preparedStatement.setInt(6, objCliente.getRol_id());
                preparedStatement.setInt(7, objCliente.getId());
                
                int totalFilasafectadas = preparedStatement.executeUpdate();
                if (totalFilasafectadas > 0) {
                    flag = true;
                }
            }
        } catch (Exception e) {
            System.out.println("Error en la actualización del cliente: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return flag;
    }

    @Override
    public boolean eliminar(Object obj) {
        Cliente objCliente = (Cliente) obj;
        boolean flag = false;
        Connection conex = abrirConexion();
        try {
            String sql = "DELETE FROM cliente WHERE numero_documento=?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setString(1, objCliente.getNumero_doc());
                int totalFilasafectadas = preparedStatement.executeUpdate();
                if (totalFilasafectadas > 0) {
                    flag = true;
                }
            }
        } catch (Exception e) {
            System.out.println("Error al eliminar el cliente: " + e.getMessage());
        } finally {
            cerrarConexion();
        }
        return flag;
    }

    @Override
    public List<Object> listarTodo() {
        List<Object> rowsQuery = new ArrayList<>();
        Connection conex = abrirConexion();
        Cliente objCliente;
        try {
            String sql = "SELECT * FROM cliente ORDER BY nombres_apellidos ASC";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    objCliente = new Cliente();
                    objCliente.setId(resultSet.getInt("id"));
                    objCliente.setNumero_doc(resultSet.getString("numero_documento"));
                    objCliente.setNombresYapellidos(resultSet.getString("nombres_apellidos"));
                    objCliente.setTelefono(resultSet.getString("telefono"));
                    objCliente.setEmail(resultSet.getString("email"));
                    objCliente.setContrasena(resultSet.getString("contrasena"));
                    objCliente.setRol_id(resultSet.getInt("rol_id"));
                    rowsQuery.add(objCliente);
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
        Cliente objCliente = (Cliente) obj;
        try {
            String sql = "SELECT * FROM cliente WHERE numero_documento = ?";
            try (PreparedStatement preparedStatement = conex.prepareStatement(sql)) {
                preparedStatement.setString(1, objCliente.getNumero_doc());
                ResultSet resultSet = preparedStatement.executeQuery();
                while (resultSet.next()) {
                    objCliente.setId(resultSet.getInt("id"));
                    objCliente.setNumero_doc(resultSet.getString("numero_documento"));
                    objCliente.setNombresYapellidos(resultSet.getString("nombres_apellidos"));
                    objCliente.setTelefono(resultSet.getString("telefono"));
                    objCliente.setEmail(resultSet.getString("email"));
                    objCliente.setContrasena(resultSet.getString("contrasena"));
                    objCliente.setRol_id(resultSet.getInt("rol_id"));
                }
            }
        } catch (SQLException ex) {
            System.out.println("Error en la adquisición de datos: " + ex.getMessage());
        } finally {
            cerrarConexion();
        }

        return objCliente;
    }
}