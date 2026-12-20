package modelo;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import static org.junit.Assert.assertEquals;
import org.junit.Test;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

public class ControlBloqueosTest {

    @Test
    public void permitePrestamoConUnaSolaDevolucionTardia() {
        Prestamo tardia = new Prestamo(
                "LAP-01",
                "1712345678",
                LocalDate.of(2026, 12, 7),
                LocalDate.of(2026, 12, 8),
                LocalDate.of(2026, 12, 10)
        );
        List<Prestamo> prestamos = Collections.singletonList(tardia);

        assertFalse(ControlBloqueos.estaBloqueado("1712345678", prestamos, LocalDate.of(2026, 12, 12)));
    }
    
@Test
    public void bloqueaUsuarioPor7DiasCon2DevolucionesTardias() {
        Prestamo tardiaReciente = new Prestamo(
                "LAP-01", "1712345678",
                LocalDate.of(2026, 12, 7), LocalDate.of(2026, 12, 8), LocalDate.of(2026, 12, 10)
        );
        Prestamo tardiaAnterior = new Prestamo(
                "PROY-01", "1712345678",
                LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 2), LocalDate.of(2026, 12, 5)
        );
        List<Prestamo> prestamos = Arrays.asList(tardiaReciente, tardiaAnterior);

        assertTrue(ControlBloqueos.estaBloqueado("1712345678", prestamos, LocalDate.of(2026, 12, 14)));
        assertEquals(LocalDate.of(2026, 12, 17), ControlBloqueos.obtenerFechaDesbloqueo("1712345678", prestamos));
    }

    @Test
    public void impidePrestamoConMotivoYFechaSiEstaBloqueado() {
        Prestamo tardia1 = new Prestamo(
                "LAP-01", "1712345678",
                LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 2), LocalDate.of(2026, 12, 5)
        );
        Prestamo tardia2 = new Prestamo(
                "PROY-01", "1712345678",
                LocalDate.of(2026, 12, 7), LocalDate.of(2026, 12, 8), LocalDate.of(2026, 12, 10)
        );
        List<Prestamo> prestamos = Arrays.asList(tardia1, tardia2);

        String mensaje = ControlBloqueos.obtenerMensajeBloqueo("1712345678", prestamos, LocalDate.of(2026, 12, 16));
        assertNotNull(mensaje);
        assertTrue(mensaje.contains("tardías"));
        assertTrue(mensaje.contains("2026-12-17"));
    }
    
    @Test
    public void permitePrestamoAlCumplirseLosSieteDias() {
        Prestamo tardia1 = new Prestamo(
                "LAP-01", "1712345678",
                LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 2), LocalDate.of(2026, 12, 5)
        );
        Prestamo tardia2 = new Prestamo(
                "PROY-01", "1712345678",
                LocalDate.of(2026, 12, 7), LocalDate.of(2026, 12, 8), LocalDate.of(2026, 12, 10)
        );
        List<Prestamo> prestamos = Arrays.asList(tardia1, tardia2);

        assertFalse(ControlBloqueos.estaBloqueado("1712345678", prestamos, LocalDate.of(2026, 12, 17)));
        assertNull(ControlBloqueos.obtenerMensajeBloqueo("1712345678", prestamos, LocalDate.of(2026, 12, 17)));
    }

    @Test
    public void devolucionesEnFechaLimiteNoBloquean() {
        Prestamo aTiempo1 = new Prestamo(
                "LAP-01", "1712345678",
                LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 2), LocalDate.of(2026, 12, 2)
        );
        Prestamo aTiempo2 = new Prestamo(
                "PROY-01", "1712345678",
                LocalDate.of(2026, 12, 5), LocalDate.of(2026, 12, 6), LocalDate.of(2026, 12, 6)
        );
        List<Prestamo> prestamos = Arrays.asList(aTiempo1, aTiempo2);

        assertFalse(ControlBloqueos.estaBloqueado("1712345678", prestamos, LocalDate.of(2026, 12, 7)));
    }

    @Test
    public void otroUsuarioSinAtrasosPuedePedirNormalmente() {
        Prestamo tardia1 = new Prestamo(
                "LAP-01", "1712345678",
                LocalDate.of(2026, 12, 1), LocalDate.of(2026, 12, 2), LocalDate.of(2026, 12, 5)
        );
        Prestamo tardia2 = new Prestamo(
                "PROY-01", "1712345678",
                LocalDate.of(2026, 12, 7), LocalDate.of(2026, 12, 8), LocalDate.of(2026, 12, 10)
        );
        List<Prestamo> prestamos = Arrays.asList(tardia1, tardia2);

        assertFalse(ControlBloqueos.estaBloqueado("1234567898", prestamos, LocalDate.of(2026, 12, 14)));
    }
    
}