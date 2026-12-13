package vic.infraestructura;

import vic.dominio.Medicamento;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.ArrayList;

public class MedicamentoRepositorioTXT implements MedicamentoRepositorio{
   // Atributos
   private String nombreArchivo;
   // Constructor
   public MedicamentoRepositorioTXT(String nombreArchivo){
     this.nombreArchivo = nombreArchivo;
   }
   // Obtener la lista de Medicamentos
   @Override
   public List<Medicamento> getAll(){
     try{
       List<String> archivo = Files.readAllLines(Path.of(nombreArchivo));
       List<Medicamento> lista = new ArrayList<>();
       for(String fila : archivo){
         String[] campos = fila.split(";");
         Medicamento medicamento = new Medicamento(
            campos[0],campos[1],campos[2],campos[3],campos[4],campos[5]
         );
         lista.add(medicamento);
       }
       return lista;
     }
     catch(Exception e){
       String mensaje = "Error al leer archivo: " + e.getMessage();
       throw new RuntimeException(mensaje, e);
     }

   }
}
