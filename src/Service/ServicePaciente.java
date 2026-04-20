package Service;

import dao.DaoPaciente;
import dao.DaoException;
import entidades.Paciente;
import java.util.List;

public class ServicePaciente {
    private DaoPaciente daoPaciente;

    public ServicePaciente() {
        daoPaciente = new DaoPaciente();
    }

    public void insertar(Paciente paciente) throws ServiceException {
        try {
            daoPaciente.insertar(paciente);
        } catch(DaoException e) {
            throw new ServiceException("Error al insertar paciente");
        }
    }

    public void modificar(Paciente paciente) throws ServiceException {
        try {
            daoPaciente.modificar(paciente);
        } catch(DaoException e) {
            throw new ServiceException("Error al modificar paciente");
        }
    }

    public Paciente consultar(int id) throws ServiceException {
        try {
            return daoPaciente.consultar(id);
        } catch(DaoException e) {
            throw new ServiceException("Error al consultar paciente");
        }
    }

    public List<Paciente> consultarTodos() throws ServiceException {
        try {
            return daoPaciente.consultarTodos();
        } catch(DaoException e) {
            throw new ServiceException("Error al listar pacientes");
        }
    }

    public void eliminar(int id) throws ServiceException {
        try {
            daoPaciente.eliminar(id);
        } catch(DaoException e) {
            throw new ServiceException("Error al eliminar paciente");
        }
    }
}