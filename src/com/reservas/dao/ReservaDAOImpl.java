package com.reservas.dao;

import com.reservas.errors.DataAccessException;
import com.reservas.model.Reserva;
import com.reservas.model.Sala;

import java.sql.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ReservaDAOImpl implements ReservaDAO {

    @Override
    public void crear(Reserva reserva) throws DataAccessException {
        String sql = "INSERT INTO reservas (id_reserva, id_sala, organizador, fecha, hora_inicio, hora_fin) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, reserva.getIdReserva());
            pstmt.setInt(2, reserva.getIdSala());
            pstmt.setString(3, reserva.getOrganizador());
            pstmt.setDate(4, Date.valueOf(reserva.getFecha()));
            pstmt.setTime(5, Time.valueOf(reserva.getHoraInicio()));
            pstmt.setTime(6, Time.valueOf(reserva.getHoraFin()));
            pstmt.executeUpdate();

        } catch (SQLException e) {
            throw new DataAccessException("Error al crear la reserva en la base de datos", e);
        }
    }

    @Override
    public Optional<Reserva> consultarPorId(String idReserva) throws DataAccessException {
        String sql = "SELECT * FROM reservas WHERE id_reserva = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, idReserva);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return Optional.of(new Reserva(
                        rs.getString("id_reserva"),
                        rs.getInt("id_sala"),
                        rs.getString("organizador"),
                        rs.getDate("fecha").toLocalDate(),
                        rs.getTime("hora_inicio").toLocalTime(),
                        rs.getTime("hora_fin").toLocalTime()
                ));
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error al consultar la reserva por ID", e);
        }
        return Optional.empty();
    }

    @Override
    public boolean cancelar(String idReserva) throws DataAccessException {
        String sql = "DELETE FROM reservas WHERE id_reserva = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, idReserva);
            int affectedRows = pstmt.executeUpdate();
            return affectedRows > 0;

        } catch (SQLException e) {
            throw new DataAccessException("Error al cancelar la reserva", e);
        }
    }

    @Override
    public List<Reserva> listar(LocalDate fechaInicio, LocalDate fechaFin, Integer idSala) throws DataAccessException {
        List<Reserva> reservas = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM reservas WHERE 1=1");

        if (fechaInicio != null) {
            sql.append(" AND fecha >= ?");
        }
        if (fechaFin != null) {
            sql.append(" AND fecha <= ?");
        }
        if (idSala != null) {
            sql.append(" AND id_sala = ?");
        }

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql.toString())) {

            int paramIndex = 1;
            if (fechaInicio != null) {
                pstmt.setDate(paramIndex++, Date.valueOf(fechaInicio));
            }
            if (fechaFin != null) {
                pstmt.setDate(paramIndex++, Date.valueOf(fechaFin));
            }
            if (idSala != null) {
                pstmt.setInt(paramIndex, idSala);
            }

            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                reservas.add(new Reserva(
                        rs.getString("id_reserva"),
                        rs.getInt("id_sala"),
                        rs.getString("organizador"),
                        rs.getDate("fecha").toLocalDate(),
                        rs.getTime("hora_inicio").toLocalTime(),
                        rs.getTime("hora_fin").toLocalTime()
                ));
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error al listar las reservas", e);
        }
        return reservas;
    }

    @Override
    public boolean verificarSolapamiento(int idSala, LocalDate fecha, LocalTime horaInicio, LocalTime horaFin) throws DataAccessException {
        String sql = "SELECT COUNT(*) FROM reservas WHERE id_sala = ? AND fecha = ? AND (? < hora_fin AND ? > hora_inicio)";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idSala);
            pstmt.setDate(2, Date.valueOf(fecha));
            pstmt.setTime(3, Time.valueOf(horaInicio));
            pstmt.setTime(4, Time.valueOf(horaFin));

            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
            return false;

        } catch (SQLException e) {
            throw new DataAccessException("Error al verificar el solapamiento de horarios", e);
        }
    }

    @Override
    public Optional<Sala> buscarSalaPorId(int idSala) throws DataAccessException {
        String sql = "SELECT * FROM salas WHERE id_sala = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, idSala);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return Optional.of(new Sala(
                        rs.getInt("id_sala"),
                        rs.getString("nombre"),
                        rs.getInt("capacidad"),
                        rs.getBoolean("activa")
                ));
            }
        } catch (SQLException e) {
            throw new DataAccessException("Error al buscar la sala por ID", e);
        }
        return Optional.empty();
    }
}
