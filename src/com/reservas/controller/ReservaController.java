package com.reservas.controller;

import com.reservas.errors.*;
import com.reservas.model.Reserva;
import com.reservas.service.ReservaService;
import com.reservas.view.ReservaView;

import java.util.List;

public class ReservaController {

    private final ReservaService reservaService;
    private final ReservaView reservaView;

    public ReservaController(ReservaService reservaService, ReservaView reservaView) {
        this.reservaService = reservaService;
        this.reservaView = reservaView;
    }

    public void iniciar() {
        while (true) {
            String opcion = reservaView.mostrarMenu();
            if (opcion == null || opcion.endsWith("Salir")) {
                reservaView.mostrarMensaje("Gracias por usar el gestor de reservas.");
                break;
            }

            try {
                switch (opcion.substring(0, 1)) {
                    case "1":
                        crearReserva();
                        break;
                    case "2":
                        consultarReserva();
                        break;
                    case "3":
                        cancelarReserva();
                        break;
                    case "4":
                        listarReservas();
                        break;
                    default:
                        reservaView.mostrarError("Opción no válida.");
                }
            } catch (BadRequestException e) {
                reservaView.mostrarError("Error 400: Datos inválidos - " + e.getMessage());
            } catch (NotFoundException e) {
                reservaView.mostrarError("Error 404: No encontrado - " + e.getMessage());
            } catch (ConflictException e) {
                reservaView.mostrarError("Error 409: Conflicto - " + e.getMessage());
            } catch (ServiceException e) {
                reservaView.mostrarError("Error 500: Error interno del servicio - " + e.getMessage() + "\nCausa: " + e.getCause().getMessage());
            } catch (Exception e) {
                reservaView.mostrarError("Error inesperado: " + e.getMessage());
            }
        }
    }

    private void crearReserva() {
        Reserva reserva = reservaView.obtenerDatosReserva();
        if (reserva != null) {
            Reserva creada = reservaService.crearReserva(reserva);
            reservaView.mostrarMensaje("Reserva creada con éxito:\n" + creada.toString());
        }
    }

    private void consultarReserva() {
        String id = reservaView.obtenerIdReserva("consultar");
        if (id != null && !id.trim().isEmpty()) {
            Reserva reserva = reservaService.consultarReserva(id);
            reservaView.mostrarReserva(reserva);
        } else {
            reservaView.mostrarError("El ID de la reserva no puede estar vacío.");
        }
    }

    private void cancelarReserva() {
        String id = reservaView.obtenerIdReserva("cancelar");
        if (id != null && !id.trim().isEmpty()) {
            reservaService.cancelarReserva(id);
            reservaView.mostrarMensaje("Reserva con ID " + id + " cancelada correctamente.");
        } else {
            reservaView.mostrarError("El ID de la reserva no puede estar vacío.");
        }
    }

    private void listarReservas() {
        String[] filtros = reservaView.obtenerFiltrosLista();
        List<Reserva> reservas = reservaService.listarReservas(filtros[0], filtros[1], filtros[2]);
        reservaView.mostrarReservas(reservas);
    }
}
