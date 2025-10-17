package com.reservas.service;

import com.reservas.model.Reserva;

import java.time.LocalDate;
import java.util.List;

public interface ReservaService {
    Reserva crearReserva(Reserva reserva);
    Reserva consultarReserva(String idReserva);
    void cancelarReserva(String idReserva);
    List<Reserva> listarReservas(String fechaInicioStr, String fechaFinStr, String idSalaStr);
}
