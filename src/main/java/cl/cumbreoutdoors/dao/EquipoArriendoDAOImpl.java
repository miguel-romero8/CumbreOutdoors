package cl.cumbreoutdoors.dao;

import cl.cumbreoutdoors.conexion.ConexionBD;
import cl.cumbreoutdoors.model.CarpaExpedicion;
import cl.cumbreoutdoors.model.EquipoArriendo;
import cl.cumbreoutdoors.model.Excursionista;
import cl.cumbreoutdoors.model.MochilaTecnica;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class EquipoArriendoDAOImpl implements EquipoArriendoDAO {

    @Override
    public List<EquipoArriendo> obtenerTodos() throws PersistenciaException {
        List<EquipoArriendo> lista = new ArrayList<>();
        String sql = "SELECT e.*, x.nombre_completo, x.telefono, x.nivel_experiencia " +
                "FROM equipo_arriendo e " +
                "INNER JOIN excursionista x ON e.rut_excursionista = x.rut";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Excursionista exc = new Excursionista(
                        rs.getString("rut_excursionista"),
                        rs.getString("nombre_completo"),
                        rs.getString("telefono"),
                        rs.getString("nivel_experiencia")
                );

                String codigo = rs.getString("codigo");
                String tipo = rs.getString("tipo");
                String marca = rs.getString("marca");
                int dias = rs.getInt("dias_arriendo");
                int garantia = rs.getInt("garantia");
                String estado = rs.getString("estado");

                if ("CarpaExpedicion".equals(tipo)) {
                    lista.add(new CarpaExpedicion(
                            codigo, marca, dias, garantia, estado, exc,
                            rs.getInt("capacidad_personas"),
                            rs.getString("resistencia_climatica")
                    ));
                } else if ("MochilaTecnica".equals(tipo)) {
                    lista.add(new MochilaTecnica(
                            codigo, marca, dias, garantia, estado, exc,
                            rs.getInt("capacidad_litros"),
                            rs.getBoolean("incluye_cubre_mochila")
                    ));
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al obtener los equipos desde la base de datos.", e);
        }
        return lista;
    }

    @Override
    public List<Excursionista> obtenerExcursionistas() throws PersistenciaException {
        List<Excursionista> lista = new ArrayList<>();
        String sql = "SELECT rut, nombre_completo, telefono, nivel_experiencia FROM excursionista";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Excursionista(
                        rs.getString("rut"),
                        rs.getString("nombre_completo"),
                        rs.getString("telefono"),
                        rs.getString("nivel_experiencia")
                ));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error al obtener los excursionistas.", e);
        }
        return lista;
    }

    @Override
    public void insertarExcursionista(Excursionista exc) throws PersistenciaException {
        String sql = "INSERT INTO excursionista (rut, nombre_completo, telefono, nivel_experiencia) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, exc.getRut());
            ps.setString(2, exc.getNombreCompleto());
            ps.setString(3, exc.getTelefono());
            ps.setString(4, exc.getNivelExperiencia());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar el excursionista: " + exc.getRut(), e);
        }
    }

    @Override
    public void insertar(EquipoArriendo equipo) throws PersistenciaException {
        String sql = "INSERT INTO equipo_arriendo (" +
                "codigo, tipo, marca, dias_arriendo, garantia, estado, rut_excursionista, " +
                "capacidad_personas, resistencia_climatica, capacidad_litros, incluye_cubre_mochila" +
                ") VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            cargarParametros(ps, equipo);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al insertar el equipo " + equipo.getCodigo() + ".", e);
        }
    }

    @Override
    public void actualizar(EquipoArriendo equipo) throws PersistenciaException {
        String sql = "UPDATE equipo_arriendo SET " +
                "tipo = ?, marca = ?, dias_arriendo = ?, garantia = ?, estado = ?, rut_excursionista = ?, " +
                "capacidad_personas = ?, resistencia_climatica = ?, capacidad_litros = ?, incluye_cubre_mochila = ? " +
                "WHERE codigo = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, equipo.getTipo());
            ps.setString(2, equipo.getMarca());
            ps.setInt(3, equipo.getDiasArriendo());
            ps.setInt(4, equipo.getGarantia());
            ps.setString(5, equipo.getEstado());
            ps.setString(6, equipo.getExcursionista().getRut());

            if (equipo instanceof CarpaExpedicion carpa) {
                ps.setInt(7, carpa.getCapacidadPersonas());
                ps.setString(8, carpa.getResistenciaClimatica());
                ps.setNull(9, Types.INTEGER);
                ps.setNull(10, Types.BOOLEAN);
            } else if (equipo instanceof MochilaTecnica mochila) {
                ps.setNull(7, Types.INTEGER);
                ps.setNull(8, Types.VARCHAR);
                ps.setInt(9, mochila.getCapacidadLitros());
                ps.setBoolean(10, mochila.isIncluyeCubreMochila());
            }

            ps.setString(11, equipo.getCodigo());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar el equipo " + equipo.getCodigo() + ".", e);
        }
    }

    @Override
    public void eliminar(String codigo) throws PersistenciaException {
        String sql = "DELETE FROM equipo_arriendo WHERE codigo = ?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar el equipo " + codigo + ".", e);
        }
    }

    private void cargarParametros(PreparedStatement ps, EquipoArriendo equipo) throws SQLException {
        ps.setString(1, equipo.getCodigo());
        ps.setString(2, equipo.getTipo());
        ps.setString(3, equipo.getMarca());
        ps.setInt(4, equipo.getDiasArriendo());
        ps.setInt(5, equipo.getGarantia());
        ps.setString(6, equipo.getEstado());
        ps.setString(7, equipo.getExcursionista().getRut());

        if (equipo instanceof CarpaExpedicion carpa) {
            ps.setInt(8, carpa.getCapacidadPersonas());
            ps.setString(9, carpa.getResistenciaClimatica());
            ps.setNull(10, Types.INTEGER);
            ps.setNull(11, Types.BOOLEAN);
        } else if (equipo instanceof MochilaTecnica mochila) {
            ps.setNull(8, Types.INTEGER);
            ps.setNull(9, Types.VARCHAR);
            ps.setInt(10, mochila.getCapacidadLitros());
            ps.setBoolean(11, mochila.isIncluyeCubreMochila());
        }
    }
}