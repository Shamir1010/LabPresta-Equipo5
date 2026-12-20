package modelo;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import org.junit.Test;
import static org.junit.Assert.assertFalse;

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
}