package vic.infraestructura;

import vic.dominio.Medicina;
import vic.dominio.Configuracion;
import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

public class MedicinaRepositorioJSON implements MedicinaRepositorio{
  // Atributos
  private String nombreArchivo;
  // Constructor
  public MedicinaRepositorioJSON(Configuracion config){
     this.nombreArchivo = config.getNombreArchivo();
  }
  // Mètodos
  @Override
  public List<Medicina> getAll(){
    List<Medicina> lista = new ArrayList<>();
    try {
      String contenido = Files.readString(Path.of(nombreArchivo));
      JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
      for(JsonElement fila: datos){
        JsonObject campos = fila.getAsJsonObject();
        String laboratorio = campos.get("laboratorio").getAsString();
        String id = campos.get("id").getAsString();
        String nombre = campos.get("nombre").getAsString();
        String precio = campos.get("precio").getAsString();
        String stock = campos.get("stock").getAsString();
        String fechaVencimiento = campos.get("fechavencimiento").getAsString();

        Medicina medicina = new Medicina(
          id,
          nombre,
          precio,
          stock,
          fechaVencimiento,
          laboratorio
        );
        lista.add(medicina);
     }
     return lista;
   }
   catch(Exception e){
     String mensaje = "Error al leer archivo JSON : " + e.getMessage();
     throw new RuntimeException(mensaje, e);
   }
  }

  @Override
  public boolean grabar(Medicina medicina){
    //TODO: Falta programar la grabación de una medicina en el archivo JSON
    return true;
  }
}
