package vic.presentacion;

import vic.dominio.Medicina;
import java.util.List;
import vic.presentacion.MedicinaSalida;


public class MedicinaConsola implements MedicinaSalida{
   @Override
   public void show(List<Medicina> lista){
     int contador = 0;
     for(Medicina medicina: lista){
        contador++;
        System.out.println(" " + contador + ")" +
                        " " + medicina.getLaboratorio() +
                        " " + medicina.getId() +
                        " " + medicina.getNombre() +
                        " " + medicina.getPrecio() +
                        " " + medicina.getStock() +
                        " " + medicina.getFechaVencimiento()
                        );
     }
   }
}
