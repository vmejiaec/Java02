package vic.dominio;

import com.google.gson.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class Configuracion{

   private static final String ARCHIVOCONFIGURACION = "configuracion.json";

   private String fuenteTipo;
   private String fuenteNombre;

   public Configuracion(){
     try{
        String contenido = Files.readString(Path.of(ARCHIVOCONFIGURACION));
        JsonArray datos = JsonParser.parseString(contenido).getAsJsonArray();
        JsonObject fila = datos.get(0).getAsJsonObject();

        this.fuenteTipo = fila.get("FuenteTipo").getAsString();
        this.fuenteNombre = fila.get("FuenteNombre").getAsString();
     }
     catch(Exception e){
        String mensaje = "Error al leer el archivo JSON : " + e.getMessage();
        throw new RuntimeException(mensaje, e);
     }
   }

   // Mètodos getters y setters
   public String getFuenteTipo (){return fuenteTipo;}
   public String getFuenteNombre (){return fuenteNombre;}
}
