package vic;

import com.sun.net.httpserver.HttpServer;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.List;

import vic.dominio.Configuracion;
import vic.presentacion.MedicinaWeb;
import vic.aplicacion.Router;
import vic.aplicacion.MedicinaRepositorioFactory;
import vic.infraestructura.MedicinaRepositorio;

public class AppWeb{
    public static void main (String[] args) {
      try{
        Configuracion config = new Configuracion();
        MedicinaRepositorio repo = MedicinaRepositorioFactory.get(config);
        MedicinaWeb medicinaWeb = new MedicinaWeb(repo);

        Router router = new Router();
        router.registrar("GET",medicinaWeb::show);

        // Crear servidor
        InetSocketAddress url = new InetSocketAddress(config.getWebUrl(),Integer.parseInt(config.getWebPuerto()) );
        HttpServer servidor = HttpServer.create(url,0);

        servidor.createContext("/web", router);
        servidor.start();
        System.out.println("Servidor iniciado en puerto "+config.getWebPuerto());

      } catch(Exception e) {
          String mensaje = "Error al iniciar el servidor WEB";
          throw new RuntimeException(mensaje, e);
      }

    }
}
