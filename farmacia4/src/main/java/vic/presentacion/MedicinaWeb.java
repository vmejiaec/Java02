package vic.presentacion;

import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class MedicinaWeb{
   public static void show(HttpExchange peticion) throws IOException {
     byte[] respuesta = Files.readAllBytes(Path.of("web/index.html"));
     peticion.getResponseHeaders().set("Content-Type","text/html; charset=UTF-8");
     peticion.sendResponseHeaders(200, respuesta.length);
     peticion.getResponseBody().write(respuesta);
     peticion.close();
   }
}
