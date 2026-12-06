package vic.presentation;

import vic.domain.Medicamento;
import vic.application.MedicamentoService;

import java.util.List;

public class MedicamentoConsole{

    private MedicamentoService service;

    public MedicamentoConsole(MedicamentoService service){
        this.service = service;
    }

    public void mostrar(){
        List<Medicamento> lista = service.listar();

        for(Medicamento m : lista){
            System.out.println(
                " - " + m.codigo() +
                " " + m.nombre() +
                " " + m.stock() +
                " " + m.precio_unitario() +
                " " + m.laboratorio() +
                " " + m.fecha_vencimiento() 
            );
        }
    }
}