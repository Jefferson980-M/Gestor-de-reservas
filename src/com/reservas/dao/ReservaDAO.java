package com.reservas.dao;

import com.reservas.errors.DataAccessException;
import com.reservas.model.Reserva;
import com.reservas.model.Sala;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public interface ReservaDAO {

    void crear(Reserva reserva) throws DataAccessException;
    Optional<Reserva> consultarPorId(String idReserva) throws DataAccessException;
    boolean cancelar(String idReserva) throws DataAccessException;
    List<Reserva> listar(LocalDate fechaInicio, LocalDate fechaFin, Integer idSala) throws DataAccessException;
    boolean verificarSolapamiento(int idSala, LocalDate fecha, LocalTime horaInicio, LocalTime horaFin) throws DataAccessException;
    Optional<Sala> buscarSalaPorId(int idSala) throws DataAccessException;
}
