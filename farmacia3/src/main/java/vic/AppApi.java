package vic;

import com.sun.net.httpserver.HttpServer;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.List;

import vic.dominio.Configuracion;
import vic.dominio.Medicina;
import vic.infraestructura.MedicinaRepositorio;
import vic.infraestructura.MedicinaRepositorioDB;
import vic.tools.MedicinaTools;

public class AppApi{
    public static void main (String[] args) throws Exception {
        Configuracion config = new Configuracion();
        MedicinaRepositorio repo = new MedicinaRepositorioDB(config);
        // Crear servidor 
        InetSocketAddress url = new InetSocketAddress(config.getApiUrl(),Integer.parseInt(config.getApiPuerto()) );
        HttpServer servidor = HttpServer.create(url,0);

        servidor.createContext(
            "/medicinas", peticion -> {
                if (!peticion.getRequestMethod().equals("GET")){
                    peticion.getResponseHeaders().set("Allow", "GET");
                    peticion.sendResponseHeaders(405, -1);
                    peticion.close();
                    return;
                }
                // Consulta a la base de datos las medicinas
                List<Medicina> lista = repo.getAll();
                JsonArray listaJson = MedicinaTools.getAsJsonArray(lista);
                // Prepara la respesta
                byte[] respuesta = listaJson.toString().getBytes(StandardCharsets.UTF_8);
                peticion.getResponseHeaders().set("Content-Type", "application/json; charset=UTF-8");
                peticion.sendResponseHeaders(200, respuesta.length);
                peticion.getResponseBody().write(respuesta);
                peticion.close();
            }
        );
        servidor.start();
        System.out.println("Servidor iniciado en puerto 8080");
    }
}
