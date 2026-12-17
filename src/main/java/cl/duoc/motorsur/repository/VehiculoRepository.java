package cl.duoc.motorsur.repository;

import cl.duoc.motorsur.dao.VehiculoDAO;
import cl.duoc.motorsur.model.Vehiculo;

import java.sql.SQLException;
import java.util.List;

public class VehiculoRepository {
    private final VehiculoDAO dao;

    public VehiculoRepository(VehiculoDAO dao) {
        this.dao = dao;
    }

    public List<Vehiculo> listarTodos() throws SQLException {
        return dao.listarTodos();
    }

    public void registrar(Vehiculo vehiculo) throws SQLException {
        if (dao.existePatente(vehiculo.getPatente())) {
            throw new IllegalArgumentException("Ya existe un vehículo registrado con la patente " + vehiculo.getPatente());
        }
        dao.insertar(vehiculo);
    }

    public void actualizar(Vehiculo vehiculo) throws SQLException {
        dao.actualizar(vehiculo);
    }

    public void eliminar(String patente) throws SQLException {
        dao.eliminar(patente);
    }
}
