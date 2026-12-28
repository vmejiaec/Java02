package vic.presentacion;

import vic.dominio.Paciente;
import java.util.List;

public class PacienteConsola{
   //Atributos
   //Constructor
   //Métodos
   public void show(List<Paciente> lista){
     int contador = 0;
     for(Paciente paciente: lista){
        contador++;
        System.out.println(" " + contador + ")" +
                        " " + paciente.getCedula() +
                        " " + paciente.getNombre() +
                        " " + paciente.getEmail() );
     }
   }
}
