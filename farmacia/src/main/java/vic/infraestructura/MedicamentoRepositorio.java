package vic.infraestructura;

import vic.dominio.Medicamento;

import java.util.List;

public interface MedicamentoRepositorio{
   public List<Medicamento> getAll();
}
