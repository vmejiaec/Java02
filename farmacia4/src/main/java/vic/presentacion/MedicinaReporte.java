package vic.presentacion;

import vic.dominio.Medicina;
import java.util.List;
import java.math.BigDecimal;
import javax.swing.JFrame;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.DefaultCategoryDataset;


public class MedicinaReporte{
   public void show(List<Medicina> lista){
     DefaultCategoryDataset datos = new DefaultCategoryDataset();
     for(Medicina medicina : lista){
       datos.addValue(
          medicina.getPrecio().multiply( BigDecimal.valueOf(medicina.getStock()) ),
          "Total",
          medicina.getNombre()
       );
     }
     JFreeChart grafico = ChartFactory.createBarChart(
       "Valor de existencias",
       "Medicina",
       "Total ($)",
       datos
     );

     JFrame ventana = new JFrame("Reporte de Medicinas");
     ventana.setSize(800,500);
     ventana.setLocationRelativeTo(null);
     ventana.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

     ventana.add(new ChartPanel(grafico));
     ventana.setVisible(true);
   }
}
