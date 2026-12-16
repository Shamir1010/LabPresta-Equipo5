package vista;

import datos.GestorPrestamos;
import java.awt.BorderLayout;
import java.time.LocalDate;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JPanel;
import modelo.Prestamo;
import modelo.Usuario;

public class PanelVencidos extends JPanel {

    private final JLabel mensaje = new JLabel();

    public PanelVencidos() {
        super(new BorderLayout());
        add(mensaje, BorderLayout.SOUTH);
    }

    void mostrar(List<Prestamo> prestamos, List<Usuario> usuarios, LocalDate hoy) {
        boolean sinVencidos = GestorPrestamos
                .obtenerPrestamosVencidos(prestamos, hoy).isEmpty();

        mensaje.setText(sinVencidos ? "No hay préstamos vencidos" : "");
    }

    String obtenerMensaje() {
        return mensaje.getText();
    }
}