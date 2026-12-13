package vic.infraestructura;

import vic.dominio.Medicamento;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.ArrayList;

import com.google.gson.*;

public class MedicamentoRepositorioJSON implements MedicamentoRepositorio {
  // Atributos
  private String nombreArchivo;
  // Constructor
  public MedicamentoRepositorioJSON(String nombreArchivo){
    this.nombreArchivo = nombreArchivo;
  }
  // Método para leer JSON
  @Override
  public List<Medicamento> getAll(){
    try {
       String contenido = Files.readString(Path.of(nombreArchivo));
       JsonArray archivo = JsonParser.parseString(contenido).getAsJsonArray();

       List<Medicamento> lista = new ArrayList<>();

       for(JsonElement fila :archivo){
          JsonObject campos = fila.getAsJsonObject();
          Medicamento medicamento = new Medicamento(
            campos.get("codigo").getAsString(),
            campos.get("nombre").getAsString(),
            campos.get("laboratorio").getAsString(),
            campos.get("stock").getAsString(),
            campos.get("precioUnitario").getAsString(),
            campos.get("fechaVencimiento").getAsString()
          );
          lista.add(medicamento);
       }
       return lista;
    }
    catch(Exception e){
       String mensaje = "Error al leer el archivo JSON: " + e.getMessage();
       throw new RuntimeException(mensaje, e);
    }
  }
}
