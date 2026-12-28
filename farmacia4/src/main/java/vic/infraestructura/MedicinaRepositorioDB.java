package vic.infraestructura;

import java.sql.*;
import vic.dominio.Medicina;
import vic.dominio.Configuracion;
import vic.infraestructura.MedicinaRepositorio;
import java.util.List;
import java.util.ArrayList;

public class MedicinaRepositorioDB implements MedicinaRepositorio{
  // Atributos
  private String DBUrl;
  private String DBUser;
  private String DBPassword;

  private String sqlConsulta = "select id, nombre,precio, stock, fechavencimiento, laboratorio from medicina;";
  private String sqlConsultaPorCodigo ="select 1 from medicina where id = ? ;" ;
  private String sqlInsert= "insert into medicina values (?,?,?,?,?,?);" ;
  // Constructor
  public MedicinaRepositorioDB(Configuracion config){
    this.DBUrl = config.getDBUrl();
    this.DBUser = config.getDBUser();
    this.DBPassword = config.getDBPass();
  }
  // Mètodos
  // Consulta todos los medicamentos de la tabla
  @Override
  public List<Medicina> getAll(){
    List<Medicina> lista = new ArrayList<>();
    try {
      // Conectarnos a la base de datos y crear un cursor
      Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
      Statement stm = conn.createStatement();
      ResultSet res = stm.executeQuery(sqlConsulta);

      while ( res.next() ) {
        Medicina medicina = new Medicina(
          res.getString("id"),
          res.getString("nombre"),
          res.getString("precio"),
          res.getString("stock"),
          res.getString("fechavencimiento"),
          res.getString("laboratorio")
        );
        lista.add(medicina);
     }
     return lista;
   }
   catch(Exception e){
     String mensaje = "Error al leer base de datos: " + e.getMessage();
     throw new RuntimeException(mensaje, e);
   }
  }

  // Consulta si existe un código en la tabla de MedicinaRepositorio
  private boolean existe(String id) {
     try {
        Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
        PreparedStatement stm = conn.prepareStatement(sqlConsultaPorCodigo);
        stm.setString(1,id);
        ResultSet res = stm.executeQuery();
        return res.next();
     }
     catch(Exception e){
       String mensaje = "Error al consultar si existe un id en la base: " + e.getMessage();
       throw new RuntimeException(mensaje, e);
   }
  }

  // Operaciòn de insert a la tabla de MedicinaRepositorio
  public boolean grabar(Medicina medicina){
     // Validar si ya existe el id de la medicina
     if (existe(medicina.getId())){
        throw new RuntimeException("Error: El id de la medicina si existe.");
     }
     // Insertar la medicina
     try {
        Connection conn = DriverManager.getConnection(DBUrl, DBUser, DBPassword);
        PreparedStatement stm = conn.prepareStatement(sqlInsert);
        stm.setString(1,medicina.getId());
        stm.setString(2,medicina.getNombre());
        stm.setBigDecimal(3,medicina.getPrecio());
        stm.setInt(4,medicina.getStock());
        stm.setDate(5, Date.valueOf( medicina.getFechaVencimiento() ) );
        stm.setString(6,medicina.getLaboratorio());
        int noFilas = stm.executeUpdate();
        return noFilas > 0;
     }
     catch(Exception e){
       String mensaje = "Error al insertar la medicina en la base: " + e.getMessage();
       throw new RuntimeException(mensaje, e);
     }
  }
}












