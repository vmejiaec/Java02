package vic.presentacion;

import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
import java.util.List;

import vic.dominio.Medicina;
import vic.infraestructura.MedicinaRepositorio;

public class MedicinaWeb{
   private MedicinaRepositorio repo;

   public MedicinaWeb(MedicinaRepositorio repo){
      this.repo = repo;
   }

   public void show(HttpExchange peticion){
      try {
         List<Medicina> lista = this.repo.getAll();
         String html = Files.readString(Path.of("web/index.html"));
         html = html.replace("</MEDICINAS>", generarTabla(lista));
         byte[] respuesta = html.getBytes(StandardCharsets.UTF_8);
         peticion.getResponseHeaders().set("Content-Type","text/html; charset=UTF-8");
         peticion.sendResponseHeaders(200, respuesta.length);
         peticion.getResponseBody().write(respuesta);
      } catch (Exception e) {
         String mensaje = "Error al crear la pàgina web de medicinas";
         throw new RuntimeException(mensaje, e);
      }
   }

   private String generarTabla(List<Medicina> lista) {

        StringBuilder filas = new StringBuilder();
        filas.append(" <table> " +
        "<thead> " +
        "    <tr>  " +
        "        <th>Id</th> " +
        "        <th>Medicina</th> " +
        "        <th>Precio</th> " +
        "        <th>Stock</th> " +
        "        <th>Vencimiento</th> " +
        "        <th>Laboratorio</th> " +
        "    </tr> " +
        "</thead> " +
        "<tbody> ");

        for (Medicina medicina : lista) {

            filas.append("""
                <tr>
                    <td>%s</td>
                    <td>%s</td>
                    <td>%s</td>
                    <td>%s</td>
                    <td>%s</td>
                    <td>%s</td>
                </tr>
                """.formatted(
                    escapar(medicina.getId()),
                    escapar(medicina.getNombre()),
                    medicina.getPrecio(),
                    medicina.getStock(),
                    medicina.getFechaVencimiento(),
                    escapar(medicina.getLaboratorio())
                ));
        }

        filas.append(" </tbody>  </table>");

        return filas.toString();
    }

    private String escapar(String texto) {
        return texto.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;");
    }
}
