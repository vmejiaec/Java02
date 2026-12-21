package vic;

import vic.dominio.Medicina;
import vic.dominio.Configuracion;
import vic.infraestructura.MedicinaRepositorio;
import vic.aplicacion.MedicinaRepositorioFactory;
import vic.presentacion.MedicinaVentana;
import java.util.List;
import java.util.ArrayList;

public class App{
   public static void main(String[] args){
      Configuracion config = new Configuracion();
      MedicinaRepositorio repo = MedicinaRepositorioFactory.get(config.getTipoArchivo(), config.getNombreArchivo());
      List<Medicina> lista = repo.getAll();
      MedicinaVentana ventana = new MedicinaVentana("Tabla de Medicinas", 800,600);
      ventana.show(lista);
   }
}









