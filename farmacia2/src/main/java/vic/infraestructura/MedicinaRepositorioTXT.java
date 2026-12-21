package vic.infraestructura;

import vic.dominio.Medicina;
import vic.dominio.Configuracion;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;

public class MedicinaRepositorioTXT implements MedicinaRepositorio{
  // Atributos
  private String nombreArchivo;
  // Constructor
  public MedicinaRepositorioTXT(Configuracion config){
     this.nombreArchivo = config.getNombreArchivo();
  }
  // Mètodos
  @Override
  public List<Medicina> getAll(){
    List<Medicina> lista = new ArrayList<>();
    try {
      List<String> contenido = Files.readAllLines(Path.of(nombreArchivo));
      for(String fila: contenido){
        String[] campos = fila.split(";");
        String laboratorio = campos[0];
        String id = campos[1];
        String nombre = campos[2];
        String precio = campos[3];
        String stock = campos[4];
        String fechaVencimiento = campos[5];

        Medicina medicina = new Medicina(
          laboratorio,
          id,
          nombre,
          precio,
          stock,
          fechaVencimiento
        );
        lista.add(medicina);
     }
     return lista;
   }
   catch(Exception e){
     String mensaje = "Error al leer archivo TXT : " + e.getMessage();
     throw new RuntimeException(mensaje, e);
   }
  }
}
