package dao;

import entidades.Turno;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DaoTurno implements IDAO<Turno> {

    private String DB_JDBC_DRIVER = "org.h2.Driver";
    private String DB_URL = "jdbc:h2:~/test";
    private String DB_USER = "gaspar";
    private String DB_PASSWORD = "";

    @Override
    public void insertar(Turno elemento) throws DaoException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            Class.forName(DB_JDBC_DRIVER);
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            preparedStatement = connection.prepareStatement("INSERT INTO TURNO VALUES(?,?,?,?,?)");

            preparedStatement.setInt(1, elemento.getId());
            preparedStatement.setInt(2, elemento.getIdPaciente());
            preparedStatement.setInt(3, elemento.getIdMedico());
            preparedStatement.setString(4, elemento.getFecha());
            preparedStatement.setString(5, elemento.getHora());

            int resultado = preparedStatement.executeUpdate();
            System.out.println("Turno insertado");
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("error " + e.getMessage());
            if (e.getMessage().contains("CONSTRAINT") || e.getMessage().contains("constraint")) {
                if (e.getMessage().contains("ID_PACIENTE")) {
                    throw new DaoException("El paciente con ese ID no existe");
                } else if (e.getMessage().contains("ID_MEDICO")) {
                    throw new DaoException("El médico con ese ID no existe");
                } else if (e.getMessage().contains("PRIMARY KEY") || e.getMessage().contains("primary key")) {
                    throw new DaoException("Ya existe un turno con ese ID");
                } else {
                    throw new DaoException("Error: Verifique que el paciente y médico existan");
                }
            } else {
                throw new DaoException("Error al insertar turno");
            }
        }
    }

    @Override
    public void modificar(Turno elemento) throws DaoException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            Class.forName(DB_JDBC_DRIVER);
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            preparedStatement = connection.prepareStatement(
                    "UPDATE TURNO SET ID_PACIENTE=?, ID_MEDICO=?, FECHA=?, HORA=? WHERE ID=?"
            );

            preparedStatement.setInt(1, elemento.getIdPaciente());
            preparedStatement.setInt(2, elemento.getIdMedico());
            preparedStatement.setString(3, elemento.getFecha());
            preparedStatement.setString(4, elemento.getHora());
            preparedStatement.setInt(5, elemento.getId());

            int resultado = preparedStatement.executeUpdate();
        } catch (ClassNotFoundException | SQLException e) {
            throw new DaoException("Error al modificar turno: " + e.getMessage());
        }
    }

    @Override
    public Turno consultar(int id) throws DaoException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        Turno turno = new Turno();
        try {
            Class.forName(DB_JDBC_DRIVER);
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            preparedStatement = connection.prepareStatement("SELECT * FROM TURNO WHERE ID=?");
            preparedStatement.setInt(1, id);
            ResultSet rs = preparedStatement.executeQuery();
            if (rs.next()) {
                turno.setId(rs.getInt("id"));
                turno.setIdPaciente(rs.getInt("id_paciente"));
                turno.setIdMedico(rs.getInt("id_medico"));
                turno.setFecha(rs.getString("fecha"));
                turno.setHora(rs.getString("hora"));
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new DaoException("Error al consultar turno: " + e.getMessage());
        }
        return turno;
    }

    @Override
    public List<Turno> consultarTodos() throws DaoException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        List<Turno> turnos = new ArrayList<>();
        try {
            Class.forName(DB_JDBC_DRIVER);
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            preparedStatement = connection.prepareStatement("SELECT * FROM TURNO");
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {
                Turno turno = new Turno();
                turno.setId(rs.getInt("id"));
                turno.setIdPaciente(rs.getInt("id_paciente"));
                turno.setIdMedico(rs.getInt("id_medico"));
                turno.setFecha(rs.getString("fecha"));
                turno.setHora(rs.getString("hora"));
                turnos.add(turno);
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new DaoException("Error en la consulta");
        }
        return turnos;
    }



    public List<String[]> consultarTodosConNombres() throws DaoException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        List<String[]> turnos = new ArrayList<>();
        try {
            Class.forName(DB_JDBC_DRIVER);
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            preparedStatement = connection.prepareStatement(
                    "SELECT T.ID, T.FECHA, T.HORA, " +
                            "P.NOMBRE AS PACIENTE_NOMBRE, P.APELLIDO AS PACIENTE_APELLIDO, " +
                            "M.NOMBRE AS MEDICO_NOMBRE, M.APELLIDO AS MEDICO_APELLIDO " +
                            "FROM TURNO T " +
                            "INNER JOIN PACIENTE P ON T.ID_PACIENTE = P.ID " +
                            "INNER JOIN MEDICO M ON T.ID_MEDICO = M.ID"
            );
            ResultSet rs = preparedStatement.executeQuery();
            while (rs.next()) {
                String[] fila = new String[7];
                fila[0] = String.valueOf(rs.getInt("ID"));
                fila[1] = rs.getString("PACIENTE_NOMBRE");
                fila[2] = rs.getString("PACIENTE_APELLIDO");
                fila[3] = rs.getString("MEDICO_NOMBRE");
                fila[4] = rs.getString("MEDICO_APELLIDO");
                fila[5] = rs.getString("FECHA");
                fila[6] = rs.getString("HORA");
                turnos.add(fila);
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new DaoException("Error en la consulta: " + e.getMessage());
        }
        return turnos;
    }

    @Override
    public void eliminar(int id) throws DaoException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            Class.forName(DB_JDBC_DRIVER);
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            preparedStatement = connection.prepareStatement("DELETE FROM TURNO WHERE ID=?");

            preparedStatement.setInt(1, id);

            int resultado = preparedStatement.executeUpdate();
        } catch (ClassNotFoundException | SQLException e) {
            throw new DaoException("Error al eliminar turno: " + e.getMessage());
        }
    }


    public boolean existeTurnoMedicoHora(int idMedico, String fecha, String hora) throws DaoException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            Class.forName(DB_JDBC_DRIVER);
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            preparedStatement = connection.prepareStatement(
                    "SELECT COUNT(*) as total FROM TURNO WHERE ID_MEDICO=? AND FECHA=? AND HORA=?"
            );
            preparedStatement.setInt(1, idMedico);
            preparedStatement.setString(2, fecha);
            preparedStatement.setString(3, hora);

            ResultSet rs = preparedStatement.executeQuery();
            if (rs.next()) {
                return rs.getInt("total") > 0;
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new DaoException("Este medico ya tiene turno en este horario");
        }
        return false;
    }


    public int contarTurnosMedicoEntreFechas(int idMedico, String fechaDesde, String fechaHasta) throws DaoException {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            Class.forName(DB_JDBC_DRIVER);
            connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            preparedStatement = connection.prepareStatement(
                    "SELECT COUNT(*) as total FROM TURNO WHERE ID_MEDICO=? AND FECHA>=? AND FECHA<=?"
            );
            preparedStatement.setInt(1, idMedico);
            preparedStatement.setString(2, fechaDesde);
            preparedStatement.setString(3, fechaHasta);

            ResultSet rs = preparedStatement.executeQuery();
            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (ClassNotFoundException | SQLException e) {
            throw new DaoException("Error al contar turnos: " + e.getMessage());
        }
        return 0;
    }
}