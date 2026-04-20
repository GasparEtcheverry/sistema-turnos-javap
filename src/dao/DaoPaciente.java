package dao;
import entidades.Paciente;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DaoPaciente implements IDAO<Paciente>{

    private String DB_JDBC_DRIVER="org.h2.Driver";

    private String DB_URL="jdbc:h2:~/test";

    private String DB_USER="gaspar";

    private String DB_PASSWORD="";



    @Override
    public void insertar(Paciente elemento) throws DaoException {
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        try {
            Class.forName(DB_JDBC_DRIVER);
            System.out.println("no hay driver");
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            System.out.println("se conecto");
            preparedStatement = connection.prepareStatement("INSERT INTO PACIENTE VALUES(?,?,?,?)");

            preparedStatement.setInt(1, elemento.getId());
            preparedStatement.setString(2, elemento.getNombre());
            preparedStatement.setString(3, elemento.getApellido());
            preparedStatement.setString(4, elemento.getDni());

            int resultado = preparedStatement.executeUpdate();
            System.out.println("se insertó");
        }
        catch (ClassNotFoundException | SQLException e)
        {
            System.out.println("error " + e.getMessage());
            throw  new DaoException("Fallo la base de datos");
        }


    }

    @Override
    public void modificar(Paciente elemento) throws DaoException {
        Connection connection=null;
        PreparedStatement preparedStatement=null;
        try {
            Class.forName(DB_JDBC_DRIVER);
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            preparedStatement = connection.prepareStatement("UPDATE PACIENTE SET NOMBRE=?,APELLIDO=?, DNI=? WHERE ID=?");

            // ✅ ORDEN CORRECTO
            preparedStatement.setString(1, elemento.getNombre());
            preparedStatement.setString(2, elemento.getApellido());
            preparedStatement.setString(3, elemento.getDni());
            preparedStatement.setInt(4, elemento.getId());

            int resultado = preparedStatement.executeUpdate();
        }
        catch (ClassNotFoundException | SQLException e)
        {
            throw  new DaoException("Fallo la base de datos");
        }
    }


    @Override
    public Paciente consultar(int id) throws DaoException { //hace un SELECT y busca paciente

        Connection connection=null;
        PreparedStatement preparedStatement=null;
        Paciente paciente=new Paciente();
        try {
            Class.forName(DB_JDBC_DRIVER);
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            preparedStatement = connection.prepareStatement("SELECT * FROM PACIENTE WHERE ID=?");
            preparedStatement.setInt(1, id);
            ResultSet rs=preparedStatement.executeQuery();
            if (rs.next())
            {
                paciente.setId(rs.getInt("id"));
                paciente.setNombre(rs.getString("nombre"));
                paciente.setApellido(rs.getString("apellido"));
                paciente.setDni(rs.getString("dni"));
            }
        }
        catch (ClassNotFoundException | SQLException e)
        {
            throw new DaoException("Error en la consulta");
        }
        return paciente;
    }


    @Override
    public List<Paciente> consultarTodos() throws DaoException { //lleva todos los pacientes a una lista

        Connection connection=null;
        PreparedStatement preparedStatement=null;
        List<Paciente> pacientes=new ArrayList<>();
        try {
            Class.forName(DB_JDBC_DRIVER);
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            preparedStatement = connection.prepareStatement("SELECT * FROM PACIENTE");
            ResultSet rs=preparedStatement.executeQuery();
            while (rs.next())
            {  Paciente paciente=new Paciente();
                paciente.setId(rs.getInt("id"));
                paciente.setNombre(rs.getString("nombre"));
                paciente.setApellido(rs.getString("apellido"));
                paciente.setDni(rs.getString("dni"));
                pacientes.add(paciente);
            }
        }
        catch (ClassNotFoundException | SQLException e)
        {
            throw new DaoException("Error en la consulta");
        }
        return pacientes;
    }


    @Override
    public void eliminar(int id) throws DaoException { //hace un DELETE para borrar paciente por su ID
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            Class.forName(DB_JDBC_DRIVER);
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            preparedStatement = connection.prepareStatement("DELETE FROM PACIENTE WHERE ID=?");

            preparedStatement.setInt(1, id);

            int resultado = preparedStatement.executeUpdate();
        }
        catch (ClassNotFoundException | SQLException e) {
            throw new DaoException("Fallo la base de datos");
        }
    }


}
