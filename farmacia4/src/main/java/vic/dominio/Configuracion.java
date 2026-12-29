package vic.dominio;

import java.nio.file.Files;
import java.nio.file.Path;
import com.google.gson.*;

public class Configuracion{
  // Constantes
  private static String ARCHIVOCONFIG = "config.json";
  // Atributos
  private String tipoEntrada;
  private String nombreArchivo;
  private String tipoSalida;
  private String plantillaHTML;
  private String DBUrl;
  private String DBUser;
  private String DBPassword;
  private String ApiUrl;
  private String ApiPuerto;
  private String ApiServicio;
  private String WebUrl;
  private String WebPuerto;
  // Constructor
  public Configuracion (){
    try {
      String contenido = Files.readString(Path.of(ARCHIVOCONFIG));
      JsonElement elemento = JsonParser.parseString(contenido);
      JsonObject fila = elemento.getAsJsonObject();
      this.tipoEntrada = fila.get("tipoEntrada").getAsString();
      this.nombreArchivo = fila.get("nombreArchivo").getAsString();
      this.tipoSalida = fila.get("tipoSalida").getAsString();
      this.plantillaHTML = fila.get("plantillaHTML").getAsString();
      this.DBUrl = fila.get("DBUrl").getAsString();
      this.DBUser = fila.get("DBUser").getAsString();
      this.DBPassword = fila.get("DBPassword").getAsString();
      this.ApiUrl = fila.get("ApiUrl").getAsString();
      this.ApiPuerto = fila.get("ApiPuerto").getAsString();
      this.ApiServicio = fila.get("ApiServicio").getAsString();
      this.ApiUrl = fila.get("WebUrl").getAsString();
      this.ApiPuerto = fila.get("WebPuerto").getAsString();
    } catch(Exception e){
      String mensaje = "Error al leer el archivo de configuracion";
      throw new RuntimeException(mensaje, e);
    }
  }
  // Mètodos
  public String getTipoEntrada(){return tipoEntrada;}
  public String getNombreArchivo(){return nombreArchivo;}
  public String getTipoSalida(){return tipoSalida;}
  public String getPlantillaHTML(){return plantillaHTML;}
  public String getDBUrl() {return DBUrl;}
  public String getDBUser() {return DBUser;}
  public String getDBPass() {return DBPassword;}
  public String getApiUrl() {return ApiUrl;}
  public String getApiPuerto() {return ApiPuerto;}
  public String getApiServicio() {return ApiServicio;}
  public String getWebUrl() {return WebUrl;}
  public String getWebPuerto() {return WebPuerto;}
}

