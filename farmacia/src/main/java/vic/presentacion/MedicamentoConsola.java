package vic.presentacion;

import vic.dominio.Medicamento;
import vic.aplicacion.MedicamentoServicio;

public class MedicamentoConsola{
  // Atributos
  private MedicamentoServicio servicio;
  // Constructor
  public MedicamentoConsola(MedicamentoServicio servicio){
    this.servicio = servicio;
  }
  // Mètodos
  public void show(){
    for (Medicamento medicamento: servicio.getAll()){
      System.out.println(
        " - " + medicamento.getCodigo() +
        " " + medicamento.getNombre()
      );
    }
  }
}
