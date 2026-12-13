package vic;

import vic.dominio.Configuracion;
import vic.infraestructura.MedicamentoRepositorio;
import vic.infraestructura.MedicamentoRepositorioFabrica;
import vic.aplicacion.MedicamentoServicio;
import vic.presentacion.MedicamentoConsola;

public class App{
   public static void main(String[] args){
      Configuracion config = new Configuracion();
      MedicamentoRepositorio repo = MedicamentoRepositorioFabrica .getRepo(config);
      MedicamentoServicio servicio = new MedicamentoServicio(repo);
      MedicamentoConsola consola = new MedicamentoConsola(servicio);
      consola.show();
   }
}
