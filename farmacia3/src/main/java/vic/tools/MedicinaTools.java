package vic.tools;

import vic.dominio.Medicina;

import java.util.List;
import java.util.ArrayList;

import com.google.gson.*;

public class MedicinaTools{
  // Mètodo para transformar una lista de medicinas en una lista JSON
  public static JsonArray getAsJsonArray(List<Medicina> lista){
    JsonArray listaJson = new JsonArray();
    for (Medicina medicina : lista){
        JsonObject fila = new JsonObject();
        fila.addProperty("id", medicina.getId());
        fila.addProperty("nombre", medicina.getNombre());
        fila.addProperty("precio", medicina.getPrecio());
        fila.addProperty("stock", medicina.getStock());
        fila.addProperty("fechavencimiento", medicina.getFechaVencimiento().toString());
        fila.addProperty("laboratorio", medicina.getLaboratorio());
        listaJson.add(fila);
    }
    return listaJson;
  }

  // Mètodo para transformar un JsonArray en una lista de medicinas
  public static List<Medicina> getAsList(JsonArray listaJson){
        List<Medicina> lista = new ArrayList<>();
        for(JsonElement fila: listaJson){
            JsonObject campos = fila.getAsJsonObject();
            Medicina medicina = new Medicina(
                campos.get("id").getAsString(),
                campos.get("nombre").getAsString(),
                campos.get("precio").getAsString(),
                campos.get("stock").getAsString(),
                campos.get("fechavencimiento").getAsString(),
                campos.get("laboratorio").getAsString()
            );
            lista.add(medicina);
        }
        return lista;
  }
}
