package modelo;

import java.time.LocalDate;
import java.util.List;

public class ControlBloqueos {

    private static final int MINIMO_TARDIAS_BLOQUEO = 2;
    private static final int DIAS_BLOQUEO = 7;

    public static LocalDate obtenerFechaDesbloqueo(String cedulaUsuario, List<Prestamo> prestamos) {
        if (cedulaUsuario == null || prestamos == null) {
            return null;
        }
        int tardias = 0;
        LocalDate ultimaTardia = null;

        for (Prestamo p : prestamos) {
            if (esDevolucionTardiaDeUsuario(p, cedulaUsuario)) {
                tardias++;
                if (ultimaTardia == null || p.getFechaDevolucion().isAfter(ultimaTardia)) {
                    ultimaTardia = p.getFechaDevolucion();
                }
            }
        }

        return (tardias >= MINIMO_TARDIAS_BLOQUEO && ultimaTardia != null)
                ? ultimaTardia.plusDays(DIAS_BLOQUEO)
                : null;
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
            if (esDevolucionTardiaDeUsuario(p, cedulaUsuario)) {
                tardias++;
            }
        }
        LocalDate fechaDesbloqueo = obtenerFechaDesbloqueo(cedulaUsuario, prestamos);
        return "El usuario está bloqueado por tener " + tardias
                + " devoluciones tardías. Podrá volver a pedir equipos desde el " + fechaDesbloqueo + ".";
    }

    private static boolean esDevolucionTardiaDeUsuario(Prestamo p, String cedulaUsuario) {
        return p != null && cedulaUsuario.equals(p.getCedulaUsuario()) && p.estaAtrasado();
    }
}