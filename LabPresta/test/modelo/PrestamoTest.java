package modelo;

import java.time.LocalDate;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
import org.junit.Test;

public class PrestamoTest {

    @Test
    public void detectaPrestamoVencidoYCalculaDiasDeAtraso() {
        LocalDate fechaPrestamo = LocalDate.of(2026, 12, 9);
        LocalDate fechaLimite = LocalDate.of(2026, 12, 10);
        LocalDate hoy = LocalDate.of(2026, 12, 12);

        Prestamo prestamo = new Prestamo("LAP-01", "1712345678", fechaPrestamo, fechaLimite, null);

        assertTrue(prestamo.estaVencido(hoy));
        assertEquals(2, prestamo.calcularDiasAtraso(hoy));
    }
}