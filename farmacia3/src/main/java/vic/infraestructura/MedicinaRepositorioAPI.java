package vic.infraestructura;

import vic.dominio.Medicina;
import vic.dominio.Configuracion;
import vic.tools.MedicinaTools;

import java.util.List;
import java.util.ArrayList;
import java.nio.file.Files;
import java.nio.file.Path;

import com.google.gson.JsonArray;
import com.google.gson.JsonParser;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

import java.net.URI;
import java.net.http.*;

public class MedicinaRepositorioAPI implements MedicinaRepositorio{
  // Atributos
  private String url;
  private HttpClient cliente;
  // Constructor
  public MedicinaRepositorioAPI(Configuracion config){
     this.url = "http://"+ config.getApiUrl()+":"+config.getApiPuerto()+"/"+config.getApiServicio();
     this.cliente = HttpClient.newHttpClient();
  }
  // Mètodos
  @Override
  public List<Medicina> getAll(){
    try {
      // Preparar la petición
      HttpRequest peticion = HttpRequest.newBuilder()
        .uri(URI.create(url))
        .GET()
        .build();
      // Consultar el api
      HttpResponse<String> respuesta = cliente.send(peticion, HttpResponse.BodyHandlers.ofString());
      if (respuesta.statusCode() != 200){
        throw new RuntimeException("Error al consultar la API.");
      }
      String contenido = respuesta.body();
      JsonArray listaJson = JsonParser.parseString(contenido).getAsJsonArray();
      List<Medicina> lista = MedicinaTools.getAsList(listaJson);

     return lista;
   }
   catch(Exception e){
     String mensaje = "Error al leer API: " + e.getMessage();
     throw new RuntimeException(mensaje, e);
   }
  }

  @Override
  public boolean grabar(Medicina medicina){
    //TODO: Falta programar la grabación de una medicina en el archivo JSON
    return true;
  }
}
