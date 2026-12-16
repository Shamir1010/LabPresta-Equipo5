package vista;

import datos.GestorPrestamos;
import java.awt.BorderLayout;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import modelo.Prestamo;
import modelo.Usuario;

public class PanelVencidos extends JPanel {

    private final JLabel mensaje = new JLabel();

    private final DefaultTableModel tablaModelo = new DefaultTableModel(
            new String[]{"Equipo", "Usuario", "Teléfono", "Días de atraso"}, 0) {
        @Override
        public boolean isCellEditable(int fila, int columna) {
            return false;
        }
    };

    public PanelVencidos() {
        super(new BorderLayout());
        add(new JScrollPane(new JTable(tablaModelo)), BorderLayout.CENTER);
        add(mensaje, BorderLayout.SOUTH);
    }

    void mostrar(List<Prestamo> prestamos, List<Usuario> usuarios, LocalDate hoy) {
        List<Prestamo> vencidos =
                GestorPrestamos.obtenerPrestamosVencidos(prestamos, hoy);

        Map<String, Usuario> usuariosPorCedula = new HashMap<>();
        for (Usuario usuario : usuarios) {
            usuariosPorCedula.put(usuario.getCedula(), usuario);
        }

        tablaModelo.setRowCount(0);
        for (Prestamo prestamo : vencidos) {
            Usuario usuario = usuariosPorCedula.get(prestamo.getCedulaUsuario());

            tablaModelo.addRow(new Object[]{
                prestamo.getCodigoEquipo(),
                usuario == null ? prestamo.getCedulaUsuario() : usuario.getNombre(),
                usuario == null ? "Sin teléfono" : usuario.getTelefono(),
                prestamo.calcularDiasAtraso(hoy)
            });
        }

        mensaje.setText(vencidos.isEmpty() ? "No hay préstamos vencidos" : "");
    }

    String obtenerMensaje() {
        return mensaje.getText();
    }
}