package com.reservas.view;

import com.reservas.model.Reserva;

import javax.swing.*;
import java.util.List;


public class ReservaView {

    public String mostrarMenu() {
        return (String) JOptionPane.showInputDialog(
                null,
                "Seleccione una opción:",
                "Gestor de Reservas",
                JOptionPane.PLAIN_MESSAGE,
                null,
                new String[]{"1. Crear Reserva", "2. Consultar Reserva", "3. Cancelar Reserva", "4. Listar Reservas", "5. Salir"},
                "1. Crear Reserva"
        );
    }

    public Reserva obtenerDatosReserva() {
        try {
            String idReserva = JOptionPane.showInputDialog("ID de la Reserva (ej: R-001):");
            if (idReserva == null) return null; // El usuario canceló

            int idSala = Integer.parseInt(JOptionPane.showInputDialog("ID de la Sala:"));
            String organizador = JOptionPane.showInputDialog("Nombre del Organizador:");
            if (organizador == null) return null;

            String fecha = JOptionPane.showInputDialog("Fecha (yyyy-MM-dd):");
            if (fecha == null) return null;

            String horaInicio = JOptionPane.showInputDialog("Hora de Inicio (HH:mm):");
            if (horaInicio == null) return null;

            String horaFin = JOptionPane.showInputDialog("Hora de Fin (HH:mm):");
            if (horaFin == null) return null;

            return new Reserva(idReserva, idSala, organizador, null, null, null) {{ 
                setFecha(java.time.LocalDate.parse(fecha)); 
                setHoraInicio(java.time.LocalTime.parse(horaInicio));
                setHoraFin(java.time.LocalTime.parse(horaFin));
            }};

        } catch (NumberFormatException e) {
            mostrarError("El ID de la sala debe ser un número.");
            return null;
        } catch (Exception e) {
            mostrarError("Formato de fecha u hora inválido. Use yyyy-MM-dd y HH:mm.");
            return null;
        }
    }

    public String obtenerIdReserva(String proposito) {
        return JOptionPane.showInputDialog("Ingrese el ID de la reserva para " + proposito + ":");
    }

    public String[] obtenerFiltrosLista() {
        String[] filtros = new String[3];
        filtros[0] = JOptionPane.showInputDialog("Filtrar por fecha de inicio (yyyy-MM-dd, opcional):");
        filtros[1] = JOptionPane.showInputDialog("Filtrar por fecha de fin (yyyy-MM-dd, opcional):");
        filtros[2] = JOptionPane.showInputDialog("Filtrar por ID de sala (opcional):");
        return filtros;
    }

    public void mostrarReservas(List<Reserva> reservas) {
        if (reservas.isEmpty()) {
            mostrarMensaje("No se encontraron reservas con los criterios seleccionados.");
            return;
        }
        StringBuilder sb = new StringBuilder("Reservas encontradas:\n\n");
        for (Reserva reserva : reservas) {
            sb.append(reserva.toString()).append("\n");
        }
        JOptionPane.showMessageDialog(null, new JScrollPane(new JTextArea(sb.toString())), "Lista de Reservas", JOptionPane.INFORMATION_MESSAGE);
    }

    public void mostrarReserva(Reserva reserva) {
        if (reserva != null) {
            mostrarMensaje("Detalles de la reserva:\n" + reserva.toString());
        } 
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "Información", JOptionPane.INFORMATION_MESSAGE);
    }

    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
