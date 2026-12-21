package vic.presentacion;

import vic.dominio.Medicina;
import vic.presentacion.MedicinaSalida;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.BorderFactory;
import java.awt.GridLayout;
import java.awt.BorderLayout;
import java.util.List;

public class MedicinaVentana implements MedicinaSalida{
   // Atributos
   private String titulo;
   private int ancho;
   private int alto;
   // Constructor
   public MedicinaVentana(String titulo, int ancho, int alto){
      this.titulo = titulo;
      this.ancho = ancho;
      this.alto = alto;
   }
   // Métodos
   @Override
   public void show(List<Medicina> lista){
      SwingUtilities.invokeLater(() -> dibujar(lista));
   }
   // Dibuja la ventana y su composición
   private void dibujar(List<Medicina> lista){
      // Creaciacion de la ventana
      JFrame ventana = new JFrame(this.titulo);
      // Configuración de su geometría
      ventana.setSize(this.ancho, this.alto);
      ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      ventana.setLocationRelativeTo(null);

      // Crear la MedicinaTabla
      MedicinaTabla tabla = new MedicinaTabla(lista);
      // Crear el formulario
      MedicinaFormulario formulario = new MedicinaFormulario();

      // Configuración del lienso de la ventana
      JPanel panelIzquierdo = new JPanel(new BorderLayout());
      panelIzquierdo.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
      panelIzquierdo.add(formulario.getPanel(),BorderLayout.NORTH);

      // Agregación de los objetos a la ventana
      ventana.add(panelIzquierdo, BorderLayout.WEST);
      ventana.add(tabla.getPanel(), BorderLayout.CENTER);

      // Configurar el evento click de la tabla de medicinas
      tabla.getTabla().getSelectionModel().addListSelectionListener(
         e -> {
           if (!e.getValueIsAdjusting()){
              Medicina medicina = tabla.getMedicinaSeleccionada();
              if (medicina != null) formulario.cargarDatos(medicina);
           }
         }
      );

      ventana.setVisible(true);
   }
}
















