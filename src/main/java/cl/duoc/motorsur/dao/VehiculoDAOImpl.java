package cl.duoc.motorsur.dao;

import cl.duoc.motorsur.model.Auto;
import cl.duoc.motorsur.model.Camion;
import cl.duoc.motorsur.model.Motocicleta;
import cl.duoc.motorsur.model.Propietario;
import cl.duoc.motorsur.model.Vehiculo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VehiculoDAOImpl implements VehiculoDAO {

    @Override
    public List<Vehiculo> listarTodos() throws SQLException {
        List<Vehiculo> lista = new ArrayList<>();
        String sql = "SELECT v.patente, v.tipo, v.marca, v.modelo, v.anio_fabricacion, v.kilometraje, v.estado, "
                + "p.rut, p.nombre_completo, p.telefono, "
                + "a.cantidad_puertas, a.combustible, "
                + "m.cilindrada, m.tipo_uso, "
                + "c.capacidad_carga, c.cantidad_ejes "
                + "FROM vehiculo v "
                + "JOIN propietario p ON v.rut_propietario = p.rut "
                + "LEFT JOIN auto a ON v.patente = a.patente "
                + "LEFT JOIN motocicleta m ON v.patente = m.patente "
                + "LEFT JOIN camion c ON v.patente = c.patente "
                + "ORDER BY v.patente";

        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Propietario prop = new Propietario(
                        rs.getString("rut"),
                        rs.getString("nombre_completo"),
                        rs.getString("telefono")
                );
                String tipo = rs.getString("tipo");
                if ("AUTO".equalsIgnoreCase(tipo)) {
                    lista.add(new Auto(
                            rs.getString("patente"),
                            prop,
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getInt("anio_fabricacion"),
                            rs.getInt("kilometraje"),
                            rs.getString("estado"),
                            rs.getInt("cantidad_puertas"),
                            rs.getString("combustible")
                    ));
                } else if ("MOTOCICLETA".equalsIgnoreCase(tipo)) {
                    lista.add(new Motocicleta(
                            rs.getString("patente"),
                            prop,
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getInt("anio_fabricacion"),
                            rs.getInt("kilometraje"),
                            rs.getString("estado"),
                            rs.getInt("cilindrada"),
                            rs.getString("tipo_uso")
                    ));
                } else {
                    lista.add(new Camion(
                            rs.getString("patente"),
                            prop,
                            rs.getString("marca"),
                            rs.getString("modelo"),
                            rs.getInt("anio_fabricacion"),
                            rs.getInt("kilometraje"),
                            rs.getString("estado"),
                            rs.getDouble("capacidad_carga"),
                            rs.getInt("cantidad_ejes")
                    ));
                }
            }
        }
        return lista;
    }

    @Override
    public void insertar(Vehiculo vehiculo) throws SQLException {
        String sqlProp = "INSERT INTO propietario (rut, nombre_completo, telefono) VALUES (?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE nombre_completo = VALUES(nombre_completo), telefono = VALUES(telefono)";
        String sqlVeh = "INSERT INTO vehiculo (patente, rut_propietario, tipo, marca, modelo, anio_fabricacion, kilometraje, estado) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.getConexion()) {
            conn.setAutoCommit(false);
            try {
                try (PreparedStatement psP = conn.prepareStatement(sqlProp)) {
                    psP.setString(1, vehiculo.getPropietario().getRut());
                    psP.setString(2, vehiculo.getPropietario().getNombreCompleto());
                    psP.setString(3, vehiculo.getPropietario().getTelefono());
                    psP.executeUpdate();
                }

                try (PreparedStatement psV = conn.prepareStatement(sqlVeh)) {
                    psV.setString(1, vehiculo.getPatente());
                    psV.setString(2, vehiculo.getPropietario().getRut());
                    psV.setString(3, vehiculo.getTipo());
                    psV.setString(4, vehiculo.getMarca());
                    psV.setString(5, vehiculo.getModelo());
                    psV.setInt(6, vehiculo.getAnioFabricacion());
                    psV.setInt(7, vehiculo.getKilometraje());
                    psV.setString(8, vehiculo.getEstado());
                    psV.executeUpdate();
                }

                if (vehiculo instanceof Auto a) {
                    String sqlA = "INSERT INTO auto (patente, cantidad_puertas, combustible) VALUES (?, ?, ?)";
                    try (PreparedStatement psA = conn.prepareStatement(sqlA)) {
                        psA.setString(1, a.getPatente());
                        psA.setInt(2, a.getCantidadPuertas());
                        psA.setString(3, a.getCombustible());
                        psA.executeUpdate();
                    }
                } else if (vehiculo instanceof Motocicleta m) {
                    String sqlM = "INSERT INTO motocicleta (patente, cilindrada, tipo_uso) VALUES (?, ?, ?)";
                    try (PreparedStatement psM = conn.prepareStatement(sqlM)) {
                        psM.setString(1, m.getPatente());
                        psM.setInt(2, m.getCilindrada());
                        psM.setString(3, m.getTipoUso());
                        psM.executeUpdate();
                    }
                } else if (vehiculo instanceof Camion c) {
                    String sqlC = "INSERT INTO camion (patente, capacidad_carga, cantidad_ejes) VALUES (?, ?, ?)";
                    try (PreparedStatement psC = conn.prepareStatement(sqlC)) {
                        psC.setString(1, c.getPatente());
                        psC.setDouble(2, c.getCapacidadCarga());
                        psC.setInt(3, c.getCantidadEjes());
                        psC.executeUpdate();
                    }
                }
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    @Override
    public void actualizar(Vehiculo vehiculo) throws SQLException {
        String sqlProp = "INSERT INTO propietario (rut, nombre_completo, telefono) VALUES (?, ?, ?) "
                + "ON DUPLICATE KEY UPDATE nombre_completo = VALUES(nombre_completo), telefono = VALUES(telefono)";
        String sqlVeh = "UPDATE vehiculo SET rut_propietario = ?, marca = ?, modelo = ?, anio_fabricacion = ?, "
                + "kilometraje = ?, estado = ? WHERE patente = ?";

        try (Connection conn = ConexionBD.getConexion()) {
            conn.setAutoCommit(false);
            try {
                try (PreparedStatement psP = conn.prepareStatement(sqlProp)) {
                    psP.setString(1, vehiculo.getPropietario().getRut());
                    psP.setString(2, vehiculo.getPropietario().getNombreCompleto());
                    psP.setString(3, vehiculo.getPropietario().getTelefono());
                    psP.executeUpdate();
                }

                try (PreparedStatement psV = conn.prepareStatement(sqlVeh)) {
                    psV.setString(1, vehiculo.getPropietario().getRut());
                    psV.setString(2, vehiculo.getMarca());
                    psV.setString(3, vehiculo.getModelo());
                    psV.setInt(4, vehiculo.getAnioFabricacion());
                    psV.setInt(5, vehiculo.getKilometraje());
                    psV.setString(6, vehiculo.getEstado());
                    psV.setString(7, vehiculo.getPatente());
                    psV.executeUpdate();
                }

                if (vehiculo instanceof Auto a) {
                    String sqlA = "UPDATE auto SET cantidad_puertas = ?, combustible = ? WHERE patente = ?";
                    try (PreparedStatement psA = conn.prepareStatement(sqlA)) {
                        psA.setInt(1, a.getCantidadPuertas());
                        psA.setString(2, a.getCombustible());
                        psA.setString(3, a.getPatente());
                        psA.executeUpdate();
                    }
                } else if (vehiculo instanceof Motocicleta m) {
                    String sqlM = "UPDATE motocicleta SET cilindrada = ?, tipo_uso = ? WHERE patente = ?";
                    try (PreparedStatement psM = conn.prepareStatement(sqlM)) {
                        psM.setInt(1, m.getCilindrada());
                        psM.setString(2, m.getTipoUso());
                        psM.setString(3, m.getPatente());
                        psM.executeUpdate();
                    }
                } else if (vehiculo instanceof Camion c) {
                    String sqlC = "UPDATE camion SET capacidad_carga = ?, cantidad_ejes = ? WHERE patente = ?";
                    try (PreparedStatement psC = conn.prepareStatement(sqlC)) {
                        psC.setDouble(1, c.getCapacidadCarga());
                        psC.setInt(2, c.getCantidadEjes());
                        psC.setString(3, c.getPatente());
                        psC.executeUpdate();
                    }
                }
                conn.commit();
            } catch (SQLException e) {
                conn.rollback();
                throw e;
            }
        }
    }

    @Override
    public void eliminar(String patente) throws SQLException {
        String sql = "DELETE FROM vehiculo WHERE patente = ?";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, patente);
            ps.executeUpdate();
        }
    }

    @Override
    public boolean existePatente(String patente) throws SQLException {
        String sql = "SELECT 1 FROM vehiculo WHERE patente = ?";
        try (Connection conn = ConexionBD.getConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, patente);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
}
