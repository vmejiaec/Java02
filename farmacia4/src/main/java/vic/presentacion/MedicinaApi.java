package vic.presentacion;

import com.sun.net.httpserver.HttpExchange;
import com.google.gson.JsonArray;

import java.util.List;
import java.nio.charset.StandardCharsets;

import vic.dominio.Medicina;
import vic.infraestructura.MedicinaRepositorio;
import vic.tools.MedicinaTools;

public class MedicinaApi{
   private MedicinaRepositorio repo;

   public MedicinaApi(MedicinaRepositorio repo){
      this.repo = repo;
   }

   public void listar(HttpExchange peticion){
     try {
        // Consulta las medicinas
        List<Medicina> lista = repo.getAll();
        JsonArray listaJson = MedicinaTools.getAsJsonArray(lista);
        byte[] respuesta = listaJson.toString().getBytes(StandardCharsets.UTF_8);
        // Prepara la respuesta
        peticion.getResponseHeaders().set("Content-Type","application/json; charset=UTF-8");
        peticion.sendResponseHeaders(200,respuesta.length);
        peticion.getResponseBody().write(respuesta);
     } catch (Exception e) {
        String mensaje = "Error al publicar la api de medicinas";
        throw new RuntimeException(mensaje, e);
     }
   }
}
