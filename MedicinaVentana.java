package vic.presentacion;

import vic.dominio.Medicina;
import javax.swing.*;
import java.awt.BorderLayout;
import java.util.List;

public class MedicinaVentana {

    // Atributos
    private String titulo;
    private int ancho;
    private int alto;

    // Constructor
    public MedicinaVentana(String titulo, int ancho, int alto) {
        this.titulo = titulo;
        this.ancho = ancho;
        this.alto = alto;
    }

    // Métodos
    public void show(List<Medicina> lista) {
        SwingUtilities.invokeLater(() -> dibujar(lista));
    }

    private void dibujar(List<Medicina> lista) {

        // Creación y configuración de la ventana
        JFrame ventana = new JFrame(titulo);
        ventana.setSize(ancho, alto);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        // Creación del formulario y la tabla
        MedicinaFormulario formulario = new MedicinaFormulario();
        MedicinaTabla tabla = new MedicinaTabla(lista);

        // Configuración del panel izquierdo
        JPanel izquierda = new JPanel(new BorderLayout());
        izquierda.add(formulario.getPanel(), BorderLayout.NORTH);

        // Distribución de los componentes
        ventana.setLayout(new BorderLayout());
        ventana.add(izquierda, BorderLayout.WEST);
        ventana.add(tabla.getPanel(), BorderLayout.CENTER);

        // Evento de selección de una fila
        tabla.getTabla().getSelectionModel()
            .addListSelectionListener(e -> {

                if (!e.getValueIsAdjusting()) {

                    Medicina medicina = tabla.getSeleccionada();

                    if (medicina != null) {
                        formulario.cargar(medicina);
                    }
                }
            });

        // Presentación de la ventana
        ventana.setVisible(true);
    }
}
