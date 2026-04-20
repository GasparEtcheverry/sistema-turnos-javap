package dao;

import entidades.Medico;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DaoMedico implements IDAO<Medico> {

    private String DB_JDBC_DRIVER = "org.h2.Driver";
    private String DB_URL = "jdbc:h2:~/test";
    private String DB_USER = "gaspar";
    private String DB_PASSWORD = "";

    @Override
    public void insertar(Medico elemento) throws DaoException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            Class.forName(DB_JDBC_DRIVER);
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            preparedStatement = connection.prepareStatement("INSERT INTO MEDICO VALUES(?,?,?,?,?,?)");

            preparedStatement.setInt(1, elemento.getId());
            preparedStatement.setString(2, elemento.getNombre());
            preparedStatement.setString(3, elemento.getApellido());
            preparedStatement.setString(4, elemento.getDni());
            preparedStatement.setString(5, elemento.getMatricula());
            preparedStatement.setDouble(6, elemento.getValorConsulta());

            int resultado = preparedStatement.executeUpdate();
            System.out.println("Médico insertado");
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("error " + e.getMessage());
            throw new DaoException("Fallo la base de datos");
        }
    }

    @Override
    public void modificar(Medico elemento) throws DaoException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            Class.forName(DB_JDBC_DRIVER);
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            preparedStatement = connection.prepareStatement(
                    "UPDATE MEDICO SET NOMBRE=?, APELLIDO=?, DNI=?, MATRICULA=?, VALORCONSULTA=? WHERE ID=?"
            );

            preparedStatement.setString(1, elemento.getNombre());
            preparedStatement.setString(2, elemento.getApellido());
            preparedStatement.setString(3, elemento.getDni());
            preparedStatement.setString(4, elemento.getMatricula());
            preparedStatement.setDouble(5, elemento.getValorConsulta());
            preparedStatement.setInt(6, elemento.getId());

            int resultado = preparedStatement.executeUpdate();
        } catch (ClassNotFoundException | SQLException e) {
            throw new DaoException("Fallo la base de datos");
        }
    }

    @Override
    public Medico consultar(int id) throws DaoException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        Medico medico = new Medico();
        try {
            Class.forName(DB_JDBC_DRIVER);
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            preparedStatement = connection.prepareStatement("SELECT * FROM MEDICO WHERE ID=?");
            preparedStatement.setInt(1, id);
            ResultSet rs = preparedStatement.executeQuery();
            if (rs.next()) {
                medico.setId(rs.getInt("id"));
                medico.setNombre(rs.getString("nombre"));
                medico.setApellido(rs.getString("apellido"));
                medico.setDni(rs.getString("dni"));
                medico.setMatricula(rs.getString("matricula"));
                medico.setValorConsulta(rs.getDouble("valorconsulta"));
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new DaoException("Error en la consulta");
        }
        return medico;
    }

    @Override
    public List<Medico> consultarTodos() throws DaoException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        List<Medico> medicos = new ArrayList<>();
        try {
            Class.forName(DB_JDBC_DRIVER);
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            preparedStatement = connection.prepareStatement("SELECT * FROM MEDICO");
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {
                Medico medico = new Medico();
                medico.setId(rs.getInt("id"));
                medico.setNombre(rs.getString("nombre"));
                medico.setApellido(rs.getString("apellido"));
                medico.setDni(rs.getString("dni"));
                medico.setMatricula(rs.getString("matricula"));
                medico.setValorConsulta(rs.getDouble("valorconsulta"));
                medicos.add(medico);
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new DaoException("Error en la consulta");
        }
        return medicos;
    }

    @Override
    public void eliminar(int id) throws DaoException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            Class.forName(DB_JDBC_DRIVER);
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            preparedStatement = connection.prepareStatement("DELETE FROM MEDICO WHERE ID=?");

            preparedStatement.setInt(1, id);

            int resultado = preparedStatement.executeUpdate();
        } catch (ClassNotFoundException | SQLException e) {
            throw new DaoException("Fallo la base de datos");
        }
    }
}