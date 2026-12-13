package vic.aplicacion;

import vic.infraestructura.MedicamentoRepositorio;
import vic.dominio.Medicamento;

import java.util.List;

public class MedicamentoServicio{
   private MedicamentoRepositorio repo;
   public MedicamentoServicio(MedicamentoRepositorio repo){
     this.repo = repo;
   }

   public List<Medicamento> getAll(){
     return repo.getAll();
   }
}
