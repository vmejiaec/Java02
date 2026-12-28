package vic.dominio;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Medicina {
   // Atributos
   private String id;
   private String nombre;
   private BigDecimal precio;
   private int stock;
   private LocalDate fechaVencimiento;
   private String laboratorio;
   // Constructores
   public Medicina(
    String id,
    String nombre,
    String precio,
    String stock,
    String fechaVencimiento,
    String laboratorio)
   {
    this.laboratorio = laboratorio;
    this.id = id;
    this.nombre = nombre;
    BigDecimal precioBD = new BigDecimal(precio);
    this.precio = precioBD ;
    int stockINT = Integer.parseInt(stock);
    this.stock = stockINT;
    LocalDate fechaLD = LocalDate.parse(fechaVencimiento); // yyyy-mm-dd
    this.fechaVencimiento = fechaLD;
   }
   // Métodos getters
   public String getLaboratorio(){return laboratorio;}
   public String getId(){return id;}
   public String getNombre(){return nombre;}
   public BigDecimal getPrecio(){return precio;}
   public int getStock(){return stock;}
   public LocalDate getFechaVencimiento(){return fechaVencimiento;}
}
