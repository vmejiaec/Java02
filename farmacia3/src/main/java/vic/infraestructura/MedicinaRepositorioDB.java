package vic.infraestructura;

import vic.dominio.Medicina;
import vic.infraestructura.MedicinaRepositorio;
import java.util.List;
import java.util.ArrayList;
import java.sql.*;

public class MedicinaRepositorioDB implements MedicinaRepositorio{
  // Atributos
  private String DB_Database;
  private String DB_User;
  private String DB_Password;
  
  private String sqlConsulta = "select codigo,nombre,laboratorio, precio, stock, fecha_vencimiento from medicina;";
  private String sqlGrabar = "insert into values (?, ?, ?, ?,?,?)";
  // Constructores
  public MedicinaRepositorioDB (String DB_Database, String DB_User, String DB_Password){
     this.DB_Database = DB_Database;
     this.DB_User = DB_User;
     this.DB_Password = DB_Password;
  }
  // Métodos
  @Override
  public List<Medicina> getAll(){
     List<Medicina> lista = new ArrayList<>();
     try{
       Connection conn = DriverManager.getConnection(DB_Database, DB_User,DB_Password);
       Statement stm = conn.createStatement();
       ResultSet res = stm.executeQuery(this.sqlConsulta);
       while(res.next()){
          Medicina medicina = new Medicina(
               res.getString("laboratorio"),
               res.getString("codigo"),
               res.getString("nombre"),
               res.getString("precio"),
               res.getString("stock"),
               res.getString("fecha_vencimiento")

          );
          lista.add(medicina);
       }
     } catch (Exception e){
       String mensaje = "Error al consultar la base de datos";
       throw new RuntimeException(mensaje, e);
     }
     return lista;
  }
 // Método para grabar una nueva medicina
  public void guardar(Medicina medicina){
     try {
        Connection conn = DriverManager.getConnection(DB_Database, DB_User, DB_Password);
        PreparedStatement pstm = conn.prepareStatement(sqlGrabar);
        pstm.setString(1,medicina.getCodigo());
        
        pstm.executeQuery();

     } catch (Exception e) {
       String mensaje = "Error al grabar una medicina en la base de datos";
       throw new RuntimeException(mensaje, e);
     }
  }
}