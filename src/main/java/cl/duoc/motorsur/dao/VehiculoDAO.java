package cl.duoc.motorsur.dao;

import cl.duoc.motorsur.model.Vehiculo;
import java.sql.SQLException;
import java.util.List;

public interface VehiculoDAO {
    List<Vehiculo> listarTodos() throws SQLException;
    void insertar(Vehiculo vehiculo) throws SQLException;
    void actualizar(Vehiculo vehiculo) throws SQLException;
    void eliminar(String patente) throws SQLException;
    boolean existePatente(String patente) throws SQLException;
}
