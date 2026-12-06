package vic.application;

import vic.domain.*;

import java.util.List;

public class MedicamentoService{
    private MedicamentoRepository repository;
    public MedicamentoService( MedicamentoRepository repository ){
        this.repository = repository;
    }

    public List<Medicamento> listar(){
        return repository.listar();
    }
}