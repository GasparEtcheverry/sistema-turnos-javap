package Service;  //El Service se encarga de la lógica, no la GUI

import dao.DaoTurno;
import dao.DaoException;
import entidades.Turno;
import java.util.List;

public class ServiceTurno {
    private DaoTurno daoTurno;

    public ServiceTurno() {
        daoTurno = new DaoTurno();
    }

    public void insertar(Turno turno) throws ServiceException {
        try {
            if (daoTurno.existeTurnoMedicoHora(turno.getIdMedico(), turno.getFecha(), turno.getHora())) {
                throw new ServiceException("Ya existe un turno para ese médico en ese horario");
            }
            daoTurno.insertar(turno);
        } catch (DaoException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    public void modificar(Turno turno) throws ServiceException {
        try {
            daoTurno.modificar(turno);
        } catch (DaoException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    public Turno consultar(int id) throws ServiceException {
        try {
            return daoTurno.consultar(id);
        } catch (DaoException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    public List<Turno> consultarTodos() throws ServiceException {
        try {
            return daoTurno.consultarTodos();
        } catch (DaoException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    public void eliminar(int id) throws ServiceException {
        try {
            daoTurno.eliminar(id);
        } catch (DaoException e) {
            throw new ServiceException(e.getMessage());
        }
    }

    public List<String[]> consultarTodosConNombres() throws ServiceException {
        try {
            return daoTurno.consultarTodosConNombres();
        } catch (DaoException e) {
            throw new ServiceException("Error al listar turnos: " + e.getMessage());
        }
    }

    public int contarTurnosMedicoEntreFechas(int idMedico, String fechaDesde, String fechaHasta) throws ServiceException {
        try {
            return daoTurno.contarTurnosMedicoEntreFechas(idMedico, fechaDesde, fechaHasta);
        } catch (DaoException e) {
            throw new ServiceException(e.getMessage());
        }
    }
}


