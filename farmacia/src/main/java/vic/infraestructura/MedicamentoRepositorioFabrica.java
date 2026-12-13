package vic.infraestructura;

import vic.dominio.Configuracion;

public class MedicamentoRepositorioFabrica{
   public static MedicamentoRepositorio getRepo(Configuracion config){
      switch(config.getFuenteTipo()){
         case "TXT" -> {
            return new MedicamentoRepositorioTXT(config.getFuenteNombre());
         }
         case "JSON" -> {
           return new MedicamentoRepositorioJSON(config.getFuenteNombre());
         }
         default -> throw new RuntimeException("Error en el tipo de la fuente en configuracion.json");
      }
   }
}
