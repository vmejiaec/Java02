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
import vic.presentacion.MedicinaApi;
import vic.tools.MedicinaTools;
import vic.presentacion.MedicinaWeb;
import vic.aplicacion.MedicinaRepositorioFactory;
import vic.aplicacion.Router;

public class AppApi{
    public static void main (String[] args) {
      try{
        Configuracion config = new Configuracion();
        MedicinaRepositorio repo = MedicinaRepositorioFactory.get(config);
        MedicinaApi medicinaApi = new MedicinaApi(repo);
        Router router = new Router();
        router.registrar("GET",medicinaApi::listar);

        // Crear servidor
        InetSocketAddress url = new InetSocketAddress(config.getApiUrl(),Integer.parseInt(config.getApiPuerto()) );
        HttpServer servidor = HttpServer.create(url,0);

        servidor.createContext("/medicinas", router);
        servidor.start();
        System.out.println("Servidor iniciado en puerto "+config.getApiPuerto());

      } catch(Exception e) {
          String mensaje = "Error al iniciar el servidor API";
          throw new RuntimeException(mensaje, e);
      }

    }
}
