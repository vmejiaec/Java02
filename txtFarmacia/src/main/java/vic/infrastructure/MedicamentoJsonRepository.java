package vic.infrastructure;

import vic.domain.*;

import com.google.gson.*;

import java.util.List;
import java.util.ArrayList;
import java.io.FileReader;
import java.io.IOException;
import java.time.LocalDate;
import java.math.BigDecimal;

public class MedicamentoJsonRepository implements MedicamentoRepository{
    
    public MedicamentoJsonRepository() {  }

    @Override
    public List<Medicamento> listar(){
        List<Medicamento> lista = new ArrayList<>();
        
        try (
            FileReader reader = new FileReader("data/medicamentos.json")
        ){
            Gson gson = new Gson();
            JsonObject[] datos = gson.fromJson(reader, JsonObject[].class);

            for (JsonObject  fila : datos){                
                Medicamento medicamento = new Medicamento(
                    fila.get("codigo").getAsString(),
                    fila.get("nombre").getAsString(),
                    fila.get("laboratorio").getAsString(),
                    fila.get("stock").getAsInt(),
                    fila.get("precio_unitario").getAsBigDecimal(),
                    LocalDate.parse(fila.get("fecha_vencimiento").getAsString())
                );
                lista.add(medicamento);
            }           

            return lista;
        }
        catch(IOException e){
            throw new RuntimeException("Error: ", e);
        }
    }
}