package datos;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import modelo.Prestamo;
import org.junit.Test;
import static org.junit.Assert.*;

public class GestorPrestamosTest {

    @Test
    public void excluyePrestamosYaDevueltosDeLaListaDeVencidos() {
        LocalDate hoy = LocalDate.of(2026, 12, 12);

        Prestamo vencidoActivo = new Prestamo(
                "LAP-01", "1712345678",
                LocalDate.of(2026, 12, 9), LocalDate.of(2026, 12, 10), null
        );
        Prestamo yaDevuelto = new Prestamo(
                "LAP-02", "1712345679",
                LocalDate.of(2026, 12, 8), LocalDate.of(2026, 12, 9), LocalDate.of(2026, 12, 11)
        );
        Prestamo alDia = new Prestamo(
                "LAP-03", "1712345680",
                LocalDate.of(2026, 12, 11), LocalDate.of(2026, 12, 14), null
        );

        List<Prestamo> todos = Arrays.asList(vencidoActivo, yaDevuelto, alDia);
        List<Prestamo> vencidos = GestorPrestamos.obtenerPrestamosVencidos(todos, hoy);

        assertEquals(1, vencidos.size());
        assertEquals("LAP-01", vencidos.get(0).getCodigoEquipo());
    }
    @Test
    public void ordenaVencidosDelMayorAlMenorAtraso() {
    // Arrange
    LocalDate hoy = LocalDate.of(2026, 12, 15);
    Prestamo dosDias = new Prestamo(
            "LAP-01", "1", hoy.minusDays(3), hoy.minusDays(2), null);
    Prestamo cincoDias = new Prestamo(
            "LAP-02", "2", hoy.minusDays(6), hoy.minusDays(5), null);

    // Act
    List<Prestamo> resultado = GestorPrestamos.obtenerPrestamosVencidos(
            Arrays.asList(dosDias, cincoDias), hoy);

    // Assert
    assertEquals(Arrays.asList(cincoDias, dosDias), resultado);
    }
}