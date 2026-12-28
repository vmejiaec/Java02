package vic.aplicacion;

import vic.infraestructura.MedicinaRepositorioTXT;
import vic.infraestructura.MedicinaRepositorioJSON;
import vic.infraestructura.MedicinaRepositorioDB;
import vic.infraestructura.MedicinaRepositorioAPI;
import vic.infraestructura.MedicinaRepositorio;
import vic.dominio.Configuracion;

public class MedicinaRepositorioFactory{
    public static MedicinaRepositorio get(Configuracion config){
      switch(config.getTipoEntrada()){
         case "TXT" -> {
              return new MedicinaRepositorioTXT(config);
           }
         case "JSON" -> {
              return new MedicinaRepositorioJSON(config);
           }
         case "DB" -> {
              return new MedicinaRepositorioDB(config);
           }
         case "API" -> {
              return new MedicinaRepositorioAPI(config);
           }
         default -> {
           throw new RuntimeException("El tipo de archivo no está contemplado");
         }
      }
  }
}
