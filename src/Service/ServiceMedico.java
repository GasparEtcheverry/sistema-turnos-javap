package Service;

import dao.DaoMedico;
import dao.DaoException;
import entidades.Medico;
import java.util.List;

public class ServiceMedico {
    private DaoMedico daoMedico;

    public ServiceMedico() {
        daoMedico = new DaoMedico();
    }

    public void insertar(Medico medico) throws ServiceException {
        try {
            daoMedico.insertar(medico);
        } catch (DaoException e) {
            throw new ServiceException("Error al insertar médico");
        }
    }

    public void modificar(Medico medico) throws ServiceException {
        try {
            daoMedico.modificar(medico);
        } catch (DaoException e) {
            throw new ServiceException("Error al modificar médico");
        }
    }

    public Medico consultar(int id) throws ServiceException {
        try {
            return daoMedico.consultar(id);
        } catch (DaoException e) {
            throw new ServiceException("Error al consultar médico");
        }
    }

    public List<Medico> consultarTodos() throws ServiceException {
        try {
            return daoMedico.consultarTodos();
        } catch (DaoException e) {
            throw new ServiceException("Error al listar médicos");
        }
    }

    public void eliminar(int id) throws ServiceException {
        try {
            daoMedico.eliminar(id);
        } catch (DaoException e) {
            throw new ServiceException("Error al eliminar médico");
        }
    }
}