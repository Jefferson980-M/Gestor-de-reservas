package com.reservas.service;

import com.reservas.dao.ReservaDAO;
import com.reservas.errors.*;
import com.reservas.model.Reserva;
import com.reservas.model.Sala;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Optional;

public class ReservaServiceImpl implements ReservaService {

    private final ReservaDAO reservaDAO;

    public ReservaServiceImpl(ReservaDAO reservaDAO) {
        this.reservaDAO = reservaDAO;
    }

    @Override
    public Reserva crearReserva(Reserva reserva) {
        validarReserva(reserva);

        try {
            // 1. Verificar existencia y estado de la sala
            Sala sala = reservaDAO.buscarSalaPorId(reserva.getIdSala())
                    .orElseThrow(() -> new NotFoundException("La sala con ID " + reserva.getIdSala() + " no existe."));

            if (!sala.isActiva()) {
                throw new ConflictException("La sala " + sala.getNombre() + " no está disponible para reservas.");
            }

            // 2. Verificar ID de reserva único
            if (reservaDAO.consultarPorId(reserva.getIdReserva()).isPresent()) {
                throw new ConflictException("El ID de reserva '" + reserva.getIdReserva() + "' ya existe.");
            }

            // 3. Verificar solapamiento de horario
            if (reservaDAO.verificarSolapamiento(reserva.getIdSala(), reserva.getFecha(), reserva.getHoraInicio(), reserva.getHoraFin())) {
                throw new ConflictException("Ya existe una reserva en ese horario para la sala seleccionada.");
            }

            // 4. Crear la reserva
            reservaDAO.crear(reserva);
            return reserva;

        } catch (DataAccessException e) {
            // Envolvemos la excepción de la capa de datos en una de servicio
            throw new ServiceException("Error técnico al intentar crear la reserva.", e);
        }
    }

    @Override
    public Reserva consultarReserva(String idReserva) {
        try {
            return reservaDAO.consultarPorId(idReserva)
                    .orElseThrow(() -> new NotFoundException("No se encontró ninguna reserva con el ID: " + idReserva));
        } catch (DataAccessException e) {
            throw new ServiceException("Error técnico al consultar la reserva.", e);
        }
    }

    @Override
    public void cancelarReserva(String idReserva) {
        try {
            boolean cancelada = reservaDAO.cancelar(idReserva);
            if (!cancelada) {
                throw new NotFoundException("No se pudo cancelar la reserva porque no se encontró el ID: " + idReserva);
            }
        } catch (DataAccessException e) {
            throw new ServiceException("Error técnico al cancelar la reserva.", e);
        }
    }

    @Override
    public List<Reserva> listarReservas(String fechaInicioStr, String fechaFinStr, String idSalaStr) {
        LocalDate fechaInicio = null;
        LocalDate fechaFin = null;
        Integer idSala = null;

        try {
            if (fechaInicioStr != null && !fechaInicioStr.trim().isEmpty()) {
                fechaInicio = LocalDate.parse(fechaInicioStr);
            }
            if (fechaFinStr != null && !fechaFinStr.trim().isEmpty()) {
                fechaFin = LocalDate.parse(fechaFinStr);
            }
            if (idSalaStr != null && !idSalaStr.trim().isEmpty()) {
                idSala = Integer.parseInt(idSalaStr);
            }
        } catch (DateTimeParseException | NumberFormatException e) {
            throw new BadRequestException("Formato de fecha (yyyy-MM-dd) o ID de sala (número) inválido.");
        }

        try {
            return reservaDAO.listar(fechaInicio, fechaFin, idSala);
        } catch (DataAccessException e) {
            throw new ServiceException("Error técnico al listar las reservas.", e);
        }
    }

    private void validarReserva(Reserva reserva) {
        if (reserva == null || reserva.getIdReserva() == null || reserva.getIdReserva().trim().isEmpty() ||
            reserva.getOrganizador() == null || reserva.getOrganizador().trim().isEmpty() ||
            reserva.getFecha() == null || reserva.getHoraInicio() == null || reserva.getHoraFin() == null) {
            throw new BadRequestException("Datos de la reserva incompletos. Todos los campos son obligatorios.");
        }

        if (reserva.getHoraInicio().isAfter(reserva.getHoraFin())) {
            throw new BadRequestException("La hora de inicio no puede ser posterior a la hora de fin.");
        }
    }
}
