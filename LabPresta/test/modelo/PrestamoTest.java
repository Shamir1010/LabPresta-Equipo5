package modelo;

import java.time.LocalDate;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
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
    
    @Test
    public void prestamoConFechaLimiteHoyNoEstaVencido() {
        LocalDate fechaPrestamo = LocalDate.of(2026, 12, 11);
        LocalDate fechaLimite = LocalDate.of(2026, 12, 12);
        LocalDate hoy = LocalDate.of(2026, 12, 12);

        Prestamo prestamo = new Prestamo("LAP-02", "1712345678", fechaPrestamo, fechaLimite, null);

        assertFalse(prestamo.estaVencido(hoy));
        assertEquals(0, prestamo.calcularDiasAtraso(hoy));
    }
    @Test
    public void devolucionDespuesDelLimiteEsTardia() {
    LocalDate limite = LocalDate.of(2026, 12, 15);
    Prestamo prestamo = new Prestamo(
            "LAP-01", "1", limite.minusDays(1), limite, limite.plusDays(1));

    assertTrue(prestamo.estaAtrasado());
    }

   @Test
    public void devolucionEnLaFechaLimiteEsATiempo() {
    LocalDate limite = LocalDate.of(2026, 12, 15);
    Prestamo prestamo = new Prestamo(
            "LAP-01", "1", limite.minusDays(1), limite, limite);

    assertFalse(prestamo.estaAtrasado());
    }
   
}