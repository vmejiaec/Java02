package vic.aplicacion;

import vic.presentacion.MedicinaSalida;
import vic.presentacion.MedicinaConsola;
import vic.presentacion.MedicinaVentana;
import vic.dominio.Configuracion;

public class MedicinaSalidaFactory{
  public static MedicinaSalida get(Configuracion config){
    switch (config.getTipoSalida()){
        case "Consola"  -> {return new MedicinaConsola(); }
        case "Ventana"  -> {return new MedicinaVentana("Listado",1000,600); }
        default  ->  { throw new RuntimeException("Error al crear clase de MedicinaSalida");}
    }
  }
}