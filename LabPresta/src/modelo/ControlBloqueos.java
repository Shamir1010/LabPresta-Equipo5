package modelo;

import java.time.LocalDate;
import java.util.List;

public class ControlBloqueos {

    public static LocalDate obtenerFechaDesbloqueo(String cedulaUsuario, List<Prestamo> prestamos) {
        if (cedulaUsuario == null || prestamos == null) {
            return null;
        }
        int tardias = 0;
        LocalDate ultimaTardia = null;

        for (Prestamo p : prestamos) {
            if (cedulaUsuario.equals(p.getCedulaUsuario()) && p.estaAtrasado()) {
                tardias++;
                if (ultimaTardia == null || p.getFechaDevolucion().isAfter(ultimaTardia)) {
                    ultimaTardia = p.getFechaDevolucion();
                }
            }
        }

        if (tardias >= 2 && ultimaTardia != null) {
            return ultimaTardia.plusDays(7);
        }
        return null;
    }

    public static boolean estaBloqueado(String cedulaUsuario, List<Prestamo> prestamos, LocalDate fechaSolicitud) {
        LocalDate fechaDesbloqueo = obtenerFechaDesbloqueo(cedulaUsuario, prestamos);
        return fechaDesbloqueo != null && fechaSolicitud != null && fechaSolicitud.isBefore(fechaDesbloqueo);
    }
    
    public static String obtenerMensajeBloqueo(String cedulaUsuario, List<Prestamo> prestamos, LocalDate fechaSolicitud) {
        if (!estaBloqueado(cedulaUsuario, prestamos, fechaSolicitud)) {
            return null;
        }
        int tardias = 0;
        for (Prestamo p : prestamos) {
            if (cedulaUsuario.equals(p.getCedulaUsuario()) && p.estaAtrasado()) {
                tardias++;
            }
        }
        LocalDate fechaDesbloqueo = obtenerFechaDesbloqueo(cedulaUsuario, prestamos);
        return "El usuario está bloqueado por tener " + tardias
                + " devoluciones tardías. Podrá volver a pedir equipos desde el " + fechaDesbloqueo + ".";
    }
    
}