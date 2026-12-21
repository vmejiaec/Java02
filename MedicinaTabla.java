package vic.presentacion;

import vic.dominio.Medicina;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import java.util.ArrayList;

public class MedicinaTabla {

    // Atributos
    private JTable tabla;
    private JScrollPane panel;
    private DefaultTableModel modelo;
    private List<Medicina> lista;

    // Constructor
    public MedicinaTabla(List<Medicina> lista) {

        this.lista = new ArrayList<>(lista);

        String[] columnas = {
            "Laboratorio",
            "Id",
            "Nombre",
            "Precio",
            "Stock",
            "Vencimiento"
        };

        modelo = new DefaultTableModel(columnas, 0);

        for (Medicina medicina : this.lista) {

            Object[] fila = {
                medicina.getLaboratorio(),
                medicina.getId(),
                medicina.getNombre(),
                medicina.getPrecio(),
                medicina.getStock(),
                medicina.getFechaVencimiento()
            };

            modelo.addRow(fila);
        }
pu
        tabla = new JTable(modelo);
        tabla.setDefaultEditor(Object.class, null);
        tabla.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        panel = new JScrollPane(tabla);
    }

    // Métodos
    public JScrollPane getPanel() {
        return panel;
    }

    public JTable getTabla() {
        return tabla;
    }

    public Medicina getSeleccionada() {

        int fila = tabla.getSelectedRow();

        if (fila == -1) {
            return null;
        }

        int indice = tabla.convertRowIndexToModel(fila);

        return lista.get(indice);
    }
}
