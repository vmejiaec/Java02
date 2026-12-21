package vic.presentacion;

import javax.swing.*;
import java.awt.GridLayout;

public class MedicinaFormulario {

    // Atributos
    private JPanel panel;

    private JTextField txtLaboratorio;
    private JTextField txtId;
    private JTextField txtNombre;
    private JTextField txtPrecio;
    private JTextField txtStock;
    private JTextField txtVencimiento;

    private JButton btnNuevo;
    private JButton btnGuardar;
    private JButton btnEliminar;

    // Constructor
    public MedicinaFormulario() {

        panel = new JPanel(new GridLayout(0, 2, 5, 5));

        txtLaboratorio = new JTextField(12);
        txtId = new JTextField(12);
        txtNombre = new JTextField(12);
        txtPrecio = new JTextField(12);
        txtStock = new JTextField(12);
        txtVencimiento = new JTextField(12);

        panel.add(new JLabel("Laboratorio"));
        panel.add(txtLaboratorio);

        panel.add(new JLabel("Id"));
        panel.add(txtId);

        panel.add(new JLabel("Nombre"));
        panel.add(txtNombre);

        panel.add(new JLabel("Precio"));
        panel.add(txtPrecio);

        panel.add(new JLabel("Stock"));
        panel.add(txtStock);

        panel.add(new JLabel("Vencimiento"));
        panel.add(txtVencimiento);

        btnNuevo = new JButton("Nuevo");
        btnGuardar = new JButton("Guardar");
        btnEliminar = new JButton("Eliminar");

        panel.add(btnNuevo);
        panel.add(btnGuardar);
        panel.add(btnEliminar);
    }

    // Métodos
    public JPanel getPanel() {
        return panel;
    }
}


