package vic.infraestructura;

import vic.dominio.Configuracion;
import vic.dominio.Medicina;
import java.sql.*;
import java.util.List;
import java.util.ArrayList;

public class MedicinaRepositorioDB implements MedicinaRepositorio{
    // Atributos
    private String sqlConsulta = "select codigo, 0 as id, nombre, precio, 0 as stock, '2026-05-01' as vencimiento from medicina";
    private String url;
    private String user;
    private String pass;
    // 
    public MedicinaRepositorioDB (Configuracion config){
        this.url = config.getDBUrl();
        this.user = config.getDBUser();
        this.pass = config.getDBPass();
    }

    public List<Medicina> getAll(){       
       List<Medicina> lista = new ArrayList<>();
       try(
         Connection conn = DriverManager.getConnection(this.url,this.user,this.pass);
         Statement sql = conn.createStatement();
         ResultSet res = sql.executeQuery(sqlConsulta);
       ){
         while (res.next()){
            Medicina medicina = new Medicina(
                res.getString("codigo"),
                res.getString("id"),
                res.getString("nombre"),
                res.getString("precio"),
                res.getString("stock"),
                res.getString("vencimiento")
            );
            lista.add (medicina);
         }
        return lista;
       } 
       catch (Exception e) {
         String mensaje = "Error getAll(): al leer la base de datos";
         throw new RuntimeException(mensaje, e);
       }
    }
    
}