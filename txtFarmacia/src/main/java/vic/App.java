package vic;

import vic.domain.*;
import vic.application.*;
import vic.infrastructure.*;
import vic.presentation.*;

public class App 
{
    public static void main( String[] args )
    {
        MedicamentoJsonRepository repositorio = new MedicamentoJsonRepository();
        MedicamentoService servicio = new MedicamentoService(repositorio);
        MedicamentoConsole consola = new MedicamentoConsole(servicio);

        consola.mostrar();
    }
}
