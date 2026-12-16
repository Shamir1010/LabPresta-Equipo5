package vista;

import java.time.LocalDate;
import java.util.Collections;
import javax.swing.SwingUtilities;
import modelo.Prestamo;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class PanelVencidosTest {

    @Test
    public void muestraMensajeCuandoNoHayVencidos() throws Exception {
        SwingUtilities.invokeAndWait(() -> {
            // Arrange
            LocalDate hoy = LocalDate.of(2026, 12, 15);
            Prestamo venceHoy = new Prestamo(
                    "LAP-01", "1", hoy.minusDays(1), hoy, null);

            // Act
            PanelVencidos panel = new PanelVencidos();
            panel.mostrar(Collections.singletonList(venceHoy),
                    Collections.emptyList(), hoy);

            // Assert
            assertEquals("No hay préstamos vencidos", panel.obtenerMensaje());
        });
    }
}