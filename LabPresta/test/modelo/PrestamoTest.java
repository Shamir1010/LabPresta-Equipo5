package modelo;

import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PrestamoTest {

    @Test
    void detectaPrestamoVencidoYCalculaDiasDeAtraso() {
        LocalDate fechaPrestamo = LocalDate.of(2026, 12, 9);
        LocalDate fechaLimite = LocalDate.of(2026, 12, 10);
        LocalDate hoy = LocalDate.of(2026, 12, 12);

        Prestamo prestamo = new Prestamo("LAP-01", "1712345678", fechaPrestamo, fechaLimite, null);

        assertTrue(prestamo.estaVencido(hoy));
        assertEquals(2, prestamo.calcularDiasAtraso(hoy));
    }
}