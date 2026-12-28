package vic.presentacion;

import vic.dominio.Medicina;

import java.util.List;

import javax.swing.JTable;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;

public class MedicinaTabla{
   // Atributos
   private JScrollPane panel;
   private JTable tabla;
   private List<Medicina> lista;
   // Constructores
   public MedicinaTabla(List<Medicina> lista){
     this.lista = lista;
     // Configurar las columnas para la tabla
      String[] columnas = {
        "Id",
        "Nombre",
        "Precio",
        "Stock",
        "Laboratorio",
        "Vencimiento"
      };
     // Configuracion del modelo de datos para la tabla
      DefaultTableModel modelo = new DefaultTableModel(columnas, 0);
      for (Medicina medicina:lista){
         Object[] fila = {
           medicina.getId(),
           medicina.getNombre(),
           medicina.getPrecio(),
           medicina.getStock(),
           medicina.getLaboratorio(),
           medicina.getFechaVencimiento()
         };
         modelo.addRow(fila);
      }
      // Creación de la tabla
       this.tabla = new JTable(modelo);
       panel = new JScrollPane(tabla);
   }
   // Métodos getters
   public JScrollPane getPanel(){return panel;}
   public JTable getTabla(){return tabla;}
   // Mètodo obtener la medicina seleccionada por el usuario
   public Medicina getMedicinaSeleccionada(){
      int fila = tabla.getSelectedRow();
      if (fila == -1) return null;
      int indice = tabla.convertRowIndexToModel(fila);

      return lista.get(indice);
   }
   // Método para cargar los datos de la tabla
   public void cargarDatos(List<Medicina> lista){
      this.tabla.clearSelection();
      this.lista = lista;
      DefaultTableModel modelo = (DefaultTableModel) this.tabla.getModel();
      modelo.setRowCount(0);
      for (Medicina medicina:lista){
         Object[] fila = {
           medicina.getId(),
           medicina.getNombre(),
           medicina.getPrecio(),
           medicina.getStock(),
           medicina.getLaboratorio(),
           medicina.getFechaVencimiento()
         };
         modelo.addRow(fila);
      }
   }
}
















