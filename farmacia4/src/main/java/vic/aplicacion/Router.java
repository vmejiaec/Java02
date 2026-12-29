package vic.aplicacion;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.util.Map;
import java.util.HashMap;

public class Router implements HttpHandler{
   private Map<String,HttpHandler> operaciones = new HashMap<>();

   public void registrar(String metodo, HttpHandler operacion){
      operaciones.put(metodo, operacion);
   }

   @Override
   public void handle(HttpExchange peticion){
      try {
         String metodo = peticion.getRequestMethod();
         HttpHandler operacion = operaciones.get(metodo);
         if (operacion == null){
            peticion.getResponseHeaders().set("Allow",String.join(", ",operaciones.keySet()));
            peticion.sendResponseHeaders(405, -1);
            return ;
         }
         operacion.handle(peticion);
      } catch (Exception e) {
         String mensaje = "Error en Router";
         throw new RuntimeException(mensaje, e);
      } finally {
         peticion.close();
      }
   }
}
