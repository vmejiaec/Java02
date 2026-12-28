package vic.presentacion;

import vic.dominio.Medicina;

import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JPanel;
import javax.swing.JButton;
import java.awt.GridLayout;
import java.awt.BorderLayout;

public class MedicinaFormulario{
  // Atributos
  private JPanel panel;
  private JTextField txtId ;
  private JTextField txtNombre;
  private JTextField txtPrecio;
  private JTextField txtStock ;
  private JTextField txtLaboratorio ;
  private JTextField txtFechaVencimiento ;
  private JButton btnGrabar ;
  private JButton btnReporte;
  // Constructores
  public MedicinaFormulario (){
     // Crear el par etiqueta-campo para cada atributo

     JLabel lblId = new JLabel("Id:") ;
     JLabel lblNombre = new JLabel("Medicina:") ;
     JLabel lblPrecio = new JLabel("Precio:") ;
     JLabel lblStock = new JLabel("Stock:") ;
     JLabel lblLaboratorio = new JLabel("Laboratorio:") ;
     JLabel lblFechaVencimiento = new JLabel("Vencimiento:") ;

     this.txtId = new JTextField(12);
     this.txtNombre = new JTextField(12);
     this.txtPrecio = new JTextField(12);
     this.txtStock = new JTextField(12);
     this.txtLaboratorio = new JTextField(12);
     this.txtFechaVencimiento = new JTextField(12);

     // Crear los botones del formulario
     this.btnGrabar = new JButton("Grabar");
     JButton btnBorrar = new JButton("Borrar");
     this.btnReporte = new JButton("Reporte");

     // Crear y configurar el panel del formulario
     this.panel = new JPanel(new GridLayout(0, 2, 5, 5));

     // Agregar los campos y los botones al panel
     panel.add(lblId);
     panel.add(txtId);

     panel.add(lblNombre);
     panel.add(txtNombre);

     panel.add(lblPrecio);
     panel.add(txtPrecio);

     panel.add(lblStock);
     panel.add(txtStock);

     panel.add(lblLaboratorio);
     panel.add(txtLaboratorio);

     panel.add(lblFechaVencimiento);
     panel.add(txtFechaVencimiento);

     panel.add(btnGrabar);
     panel.add(btnBorrar);

     panel.add(btnReporte);
  }
  // Métodos getters
  public JPanel getPanel(){return this.panel;}
  public JButton getBotonGrabar(){return this.btnGrabar;}
  public JButton getBotonReporte(){return this.btnReporte;}
  // Mètodo para cargar datos de una medicina en los campos del formulario
  public void cargarDatos(Medicina medicina){
     this.txtId.setText(medicina.getId());
     this.txtNombre.setText(medicina.getNombre());
     this.txtPrecio.setText(String.valueOf(medicina.getPrecio())) ;
     this.txtStock.setText(String.valueOf(medicina.getStock())) ;
     this.txtLaboratorio.setText(medicina.getLaboratorio()) ;
     this.txtFechaVencimiento.setText(String.valueOf(medicina.getFechaVencimiento())) ;
  }
  // Método para leerDatos de los campos del formulario
  public Medicina leerDatos(){
     Medicina medicina = new Medicina (
        this.txtId.getText(),
        this.txtNombre.getText(),
        this.txtPrecio.getText(),
        this.txtStock.getText(),
        this.txtFechaVencimiento.getText(),
        this.txtLaboratorio.getText()
     );
     return medicina;
  }
}

